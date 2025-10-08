package a15;

import android.app.Activity;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.sdk.platformtools.m2;
import p53.s1;

/* loaded from: classes6.dex */
public final class f0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f611a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f612b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f613c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ey4.a f614d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p35.h f615e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f616f;

    public f0(String str, Activity activity, String str2, ey4.a aVar, p35.h hVar, a1 a1Var) {
        this.f611a = str;
        this.f612b = activity;
        this.f613c = str2;
        this.f614d = aVar;
        this.f615e = hVar;
        this.f616f = a1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        String str2;
        SourceImgInfo sourceImgInfo;
        if (!z16 || (str2 = this.f611a) == null) {
            return;
        }
        m2.j(a1.f577r, "recentForward, onDialogClick, forwarding imgMsg", null);
        lq4.a aVar = lq4.b.f299301a;
        if (str == null) {
            str = "";
        }
        aVar.a(str2, str, 0);
        p53.z0 z0VarA = s1.a();
        Activity activity = this.f612b;
        String str3 = this.f611a;
        String str4 = this.f613c;
        un4.k kVarO = this.f614d.o();
        un4.j jVarK = kVarO != null ? kVarO.k() : null;
        if (jVarK == null) {
            m2.j("MicroMsg.SourceImgInfo", "from, msgSourceImgInfo is null", null);
        } else {
            String strM = jVarK.m();
            if (strM != null) {
                sourceImgInfo = new SourceImgInfo(strM, jVarK.k());
                ((u5) z0VarA).Ca(activity, str3, str4, 1, "", "", null, null, sourceImgInfo);
                Activity activity2 = this.f612b;
                com.tencent.mm.ui.widget.snackbar.j.b(activity2.getString(R.string.fw6), null, activity2, null, null);
                this.f615e.t();
                this.f616f.f580e = null;
            }
            m2.j("MicroMsg.SourceImgInfo", "from, ImgSourceUrl is null", null);
        }
        sourceImgInfo = null;
        ((u5) z0VarA).Ca(activity, str3, str4, 1, "", "", null, null, sourceImgInfo);
        Activity activity22 = this.f612b;
        com.tencent.mm.ui.widget.snackbar.j.b(activity22.getString(R.string.fw6), null, activity22, null, null);
        this.f615e.t();
        this.f616f.f580e = null;
    }
}
