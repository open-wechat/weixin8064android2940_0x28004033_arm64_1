package com.tencent.mm.plugin.wallet_core.id_verify.util;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.wallet_core.g;
import qf4.a;
import qf4.c;
import qf4.d;
import qf4.e;
import qf4.f;
import qf4.q;
import rg0.j1;
import tw4.e1;

/* loaded from: classes10.dex */
public class RealnameGuideHelper implements Parcelable {
    public static final Parcelable.Creator<RealnameGuideHelper> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public SetPwdInfo f169485d;

    /* renamed from: e, reason: collision with root package name */
    public String f169486e;

    /* renamed from: f, reason: collision with root package name */
    public String f169487f;

    /* renamed from: g, reason: collision with root package name */
    public String f169488g;

    /* renamed from: h, reason: collision with root package name */
    public String f169489h;

    /* renamed from: i, reason: collision with root package name */
    public String f169490i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f169491m;

    /* renamed from: n, reason: collision with root package name */
    public int f169492n;

    public RealnameGuideHelper() {
        this.f169488g = "";
        this.f169489h = "";
        this.f169490i = "";
        this.f169491m = false;
    }

    public boolean a(MMActivity mMActivity, Bundle bundle, DialogInterface.OnClickListener onClickListener, g gVar) {
        return b(mMActivity, bundle, onClickListener, gVar, false);
    }

    public boolean b(MMActivity mMActivity, Bundle bundle, DialogInterface.OnClickListener onClickListener, g gVar, boolean z16) {
        if (this.f169491m) {
            return false;
        }
        if ("1".equals(this.f169486e)) {
            if (!this.f169491m) {
                this.f169491m = true;
            }
            return q.g(mMActivity, this.f169487f, 0, this.f169488g, this.f169489h, bundle, z16, onClickListener, gVar, this.f169492n, 1);
        }
        if (!"2".equals(this.f169486e) || x8.K0(this.f169490i)) {
            return false;
        }
        if (!this.f169491m) {
            this.f169491m = true;
        }
        q.h(mMActivity, this.f169487f, this.f169490i, this.f169488g, this.f169489h, z16, onClickListener);
        return true;
    }

    public boolean c(MMActivity mMActivity, Bundle bundle, DialogInterface.OnClickListener onClickListener, g gVar, boolean z16) {
        boolean z17 = false;
        if (this.f169491m) {
            return false;
        }
        SetPwdInfo setPwdInfo = this.f169485d;
        if (setPwdInfo != null && setPwdInfo.f169493d == 1) {
            int i16 = this.f169492n;
            String str = setPwdInfo.f169494e;
            String string = setPwdInfo.f169495f;
            String string2 = setPwdInfo.f169496g;
            j1.i();
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_WALLET_SET_PWD_TIP_INT_SYNC;
            int iIntValue = ((Integer) r2VarD.m(y2Var, 0)).intValue();
            m2.j("MicroMsg.RealnameVerifyUtil", "showSetPwdDialog count %s", Integer.valueOf(iIntValue));
            if (iIntValue < 3) {
                j1.i();
                j1.u().d().x(y2Var, Integer.valueOf(iIntValue + 1));
                if (x8.K0(string)) {
                    string = mMActivity.getString(R.string.f46319sg);
                }
                if (x8.K0(string2)) {
                    string2 = mMActivity.getString(R.string.f46478x1);
                }
                g0 g0VarA = e1.A(mMActivity, str, "", string2, string, new d(bundle, i16, mMActivity, z16), onClickListener == null ? new c(z16, mMActivity) : onClickListener, R.color.aaq);
                if (g0VarA != null) {
                    g0VarA.setOnCancelListener(new e(z16, mMActivity));
                    g0VarA.setOnDismissListener(new f(z16, mMActivity));
                }
                z17 = true;
            }
            if (z17 && !this.f169491m) {
                this.f169491m = true;
            }
        }
        return z17;
    }

    public void d(String str, String str2, String str3, String str4, String str5, int i16) {
        this.f169485d = null;
        this.f169486e = str;
        this.f169487f = str2;
        this.f169488g = str3;
        this.f169489h = str4;
        this.f169490i = str5;
        this.f169492n = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelable(this.f169485d, i16);
        parcel.writeString(this.f169486e);
        parcel.writeString(this.f169487f);
        parcel.writeString(this.f169488g);
        parcel.writeString(this.f169489h);
        parcel.writeString(this.f169490i);
        parcel.writeByte(this.f169491m ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f169492n);
    }

    public RealnameGuideHelper(Parcel parcel) {
        this.f169488g = "";
        this.f169489h = "";
        this.f169490i = "";
        this.f169491m = false;
        this.f169485d = (SetPwdInfo) parcel.readParcelable(SetPwdInfo.class.getClassLoader());
        this.f169486e = parcel.readString();
        this.f169487f = parcel.readString();
        this.f169488g = parcel.readString();
        this.f169489h = parcel.readString();
        this.f169490i = parcel.readString();
        this.f169491m = parcel.readByte() != 0;
        this.f169492n = parcel.readInt();
    }
}
