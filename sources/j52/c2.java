package j52;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f276928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f276929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f276930f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(s3 s3Var, Context context, di5.l lVar) {
        super(2);
        this.f276928d = s3Var;
        this.f276929e = context;
        this.f276930f = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        Integer num = (Integer) obj;
        String str = (String) obj2;
        StringBuilder sb6 = new StringBuilder("cancelLongFeedGen retCode:");
        sb6.append(num);
        sb6.append(", retMsg:");
        sb6.append(str == null ? "" : str);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", sb6.toString(), null);
        di5.l lVar = this.f276930f;
        s3 s3Var = this.f276928d;
        Context context = this.f276929e;
        if (num != null && num.intValue() == 0) {
            String string = s3Var.getContext().getResources().getString(R.string.nn9);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = string;
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            lVar.invoke(Boolean.TRUE);
        } else {
            if (str == null || str.length() == 0) {
                String string2 = s3Var.getContext().getResources().getString(R.string.nn7);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var2.f198353c = string2;
                b4Var2.c();
                lVar.invoke(Boolean.FALSE);
            } else {
                int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var3 = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var3.f198353c = str;
                b4Var3.c();
            }
        }
        return oh5.f0.f319900a;
    }
}
