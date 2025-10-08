package u70;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class x extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ WeakReference f370687e;

    /* renamed from: f */
    public final /* synthetic */ String f370688f;

    /* renamed from: g */
    public final /* synthetic */ String f370689g;

    /* renamed from: h */
    public final /* synthetic */ String f370690h;

    /* renamed from: i */
    public final /* synthetic */ long f370691i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(WeakReference weakReference, String str, String str2, String str3, long j16) {
        super(1, null);
        this.f370687e = weakReference;
        this.f370688f = str;
        this.f370689g = str2;
        this.f370690h = str3;
        this.f370691i = j16;
    }

    @Override // p53.a
    public void a(View widget) {
        kotlin.jvm.internal.o.g(widget, "widget");
        Context context = (Context) this.f370687e.get();
        if (context != null) {
            String str = this.f370689g;
            String str2 = this.f370690h;
            Intent intent = new Intent();
            String str3 = this.f370688f;
            intent.putExtra("Contact_User", str3);
            intent.putExtra("view_mode", true);
            intent.putExtra("contact_set_remark_from_recommend", str);
            intent.putExtra("contact_add_phone_from_recommend", str2);
            e1 e1Var = e1.f370457a;
            ah0.v.J(null, new v0(str3 == null ? "" : str3));
            long j16 = this.f370691i;
            if (j16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HandleRecommendRemarkSendTipClickListener", "onClickImp() called launch no img", null);
                ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.j(intent, context);
                if (context instanceof Activity) {
                    ((Activity) context).overridePendingTransition(R.anim.df, R.anim.p);
                    return;
                }
                return;
            }
            i8 i8VarN = sn0.g0.U0.n(str3, j16);
            Context context2 = widget.getContext();
            kotlinx.coroutines.x0 x0VarA = us4.m.a(widget);
            if (i8VarN != null) {
                kotlinx.coroutines.l.d(x0VarA, null, null, new w(context2, i8VarN, intent, str, str2, context, null), 3, null);
            }
        }
    }
}
