package com.tencent.mm.plugin.setting.ui.setting.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.i1;
import hp3.f;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o20.e;
import oa.a;
import oa.b;
import ph5.c0;
import ru0.c;
import xp3.d;
import yt4.e1;
import yt4.n0;
import zt4.i;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB!\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\b\u001a\u0010\u001eR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/view/SettingPermissionView;", "Landroid/widget/FrameLayout;", "", "f", "Ljava/lang/String;", "getPermission", "()Ljava/lang/String;", "setPermission", "(Ljava/lang/String;)V", "permission", "g", "getBusiness", "setBusiness", "business", "Lo20/e;", "r", "Lo20/e;", "getOnAddr", "()Lo20/e;", "setOnAddr", "(Lo20/e;)V", "onAddr", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class SettingPermissionView extends FrameLayout {

    /* renamed from: s, reason: collision with root package name */
    public static final List f152122s = c0.i("chatting", "radar", "face2face_group", "sns", "finder", "live", "scan", "shake", "story", a.SEARCH, "nearby", "game", "nearby_appbrand", "mine", "status", "fav", "card", "musicplayer", "net_check", "wifi_info", "pay", "biz", "webview", "contact", "emoji", "sport", "mail", "voiceprint", "add_contact", "contact_remark", "wechatout", "savefile", "appbrand", "ting", "red_packet");

    /* renamed from: t, reason: collision with root package name */
    public static final List f152123t = c0.i(b.LOCATION, "contact", "storage", "camera", "microphone", "bluetooth", "healthy", "overlay");

    /* renamed from: d, reason: collision with root package name */
    public View f152124d;

    /* renamed from: e, reason: collision with root package name */
    public Context f152125e;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public String permission;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public String business;

    /* renamed from: h, reason: collision with root package name */
    public TextView f152128h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f152129i;

    /* renamed from: m, reason: collision with root package name */
    public r4 f152130m;

    /* renamed from: n, reason: collision with root package name */
    public i1 f152131n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f152132o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f152133p;

    /* renamed from: q, reason: collision with root package name */
    public final c f152134q;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public e onAddr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingPermissionView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f152134q = new d(this);
        this.onAddr = new xp3.e(this);
        c(attrs, 0);
        b(context);
    }

    public final boolean a(String str, String str2) {
        return !((e1) ((n0) bv4.n0.c(n0.class))).Ra(str, str2);
    }

    public final void b(Context context) {
        String string;
        this.f152125e = context;
        if (context == null) {
            o.o("mContext");
            throw null;
        }
        View viewInflate = ad.b(context).inflate(R.layout.ckq, this);
        o.f(viewInflate, "inflate(...)");
        this.f152124d = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.ktp);
        o.f(viewFindViewById, "findViewById(...)");
        this.f152128h = (TextView) viewFindViewById;
        View view = this.f152124d;
        if (view == null) {
            o.o("root");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.kto);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f152129i = (TextView) viewFindViewById2;
        TextView textView = this.f152128h;
        if (textView == null) {
            o.o("mItemNameTextView");
            throw null;
        }
        HashMap map = i.f447424a;
        textView.setText((CharSequence) i.f447427d.get(getBusiness()));
        TextView textView2 = this.f152129i;
        if (textView2 == null) {
            o.o("mItemStatusTextView");
            throw null;
        }
        r4 r4Var = this.f152130m;
        if (r4Var == null) {
            o.o("mmkv");
            throw null;
        }
        if (r4Var.getBoolean(getBusiness(), a(getPermission(), getBusiness()))) {
            string = "";
        } else {
            Context context2 = this.f152125e;
            if (context2 == null) {
                o.o("mContext");
                throw null;
            }
            string = context2.getString(R.string.ivr);
        }
        textView2.setText(string);
        View view2 = this.f152124d;
        if (view2 == null) {
            o.o("root");
            throw null;
        }
        view2.setBackgroundResource(R.drawable.f38782au1);
        View view3 = this.f152124d;
        if (view3 == null) {
            o.o("root");
            throw null;
        }
        view3.setOnClickListener(new xp3.c(this));
        r4 r4Var2 = this.f152130m;
        if (r4Var2 != null) {
            this.f152133p = r4Var2.getBoolean(getBusiness(), a(getPermission(), getBusiness()));
        } else {
            o.o("mmkv");
            throw null;
        }
    }

    public final void c(AttributeSet attributeSet, int i16) {
        String str;
        String str2;
        boolean z16 = false;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.f264297a, i16, 0);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(1, -1));
        int iIntValue = numValueOf.intValue();
        List list = f152123t;
        if (!(1 <= iIntValue && iIntValue <= list.size())) {
            numValueOf = null;
        }
        if (numValueOf == null || (str = (String) list.get(numValueOf.intValue() - 1)) == null) {
            str = "unknown_permission";
        }
        setPermission(str);
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(0, -1));
        int iIntValue2 = numValueOf2.intValue();
        List list2 = f152122s;
        if (1 <= iIntValue2 && iIntValue2 <= list2.size()) {
            z16 = true;
        }
        Integer num = z16 ? numValueOf2 : null;
        if (num == null || (str2 = (String) list2.get(num.intValue() - 1)) == null) {
            str2 = "unknown_business";
        }
        setBusiness(str2);
        r4 r4VarCa = ((e1) ((n0) bv4.n0.c(n0.class))).Ca(getPermission());
        o.f(r4VarCa, "getPermissionConfigMMkv(...)");
        this.f152130m = r4VarCa;
    }

    public final String getBusiness() {
        String str = this.business;
        if (str != null) {
            return str;
        }
        o.o("business");
        throw null;
    }

    public final e getOnAddr() {
        return this.onAddr;
    }

    public final String getPermission() {
        String str = this.permission;
        if (str != null) {
            return str;
        }
        o.o("permission");
        throw null;
    }

    public final void setBusiness(String str) {
        o.g(str, "<set-?>");
        this.business = str;
    }

    public final void setOnAddr(e eVar) {
        o.g(eVar, "<set-?>");
        this.onAddr = eVar;
    }

    public final void setPermission(String str) {
        o.g(str, "<set-?>");
        this.permission = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingPermissionView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f152134q = new d(this);
        this.onAddr = new xp3.e(this);
        c(attrs, i16);
        b(context);
    }
}
