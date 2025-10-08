package t42;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGComposition;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import wq4.ds4;
import wq4.w26;

/* loaded from: classes2.dex */
public final class k3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f361042d;

    /* renamed from: e */
    public final /* synthetic */ o3 f361043e;

    /* renamed from: f */
    public final /* synthetic */ int f361044f;

    /* renamed from: g */
    public final /* synthetic */ w26 f361045g;

    /* renamed from: h */
    public final /* synthetic */ PAGView f361046h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(o3 o3Var, int i16, w26 w26Var, PAGView pAGView, Continuation continuation) {
        super(2, continuation);
        this.f361043e = o3Var;
        this.f361044f = i16;
        this.f361045g = w26Var;
        this.f361046h = pAGView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k3(this.f361043e, this.f361044f, this.f361045g, this.f361046h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        String string2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f361042d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        w26 w26Var = this.f361045g;
        int i17 = this.f361044f;
        o3 o3Var = this.f361043e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object objY = ph5.n0.Y(o3Var.A, i17);
            ds4 ds4Var = (ds4) w26Var.getCustom(44);
            if (kotlin.jvm.internal.o.b(objY, ds4Var != null ? ds4Var.getString(0) : null) || i17 > o3Var.A.size()) {
                String str = o3Var.f361131v;
                StringBuilder sb6 = new StringBuilder("index ");
                sb6.append(i17);
                sb6.append(' ');
                ds4 ds4Var2 = (ds4) w26Var.getCustom(44);
                sb6.append(ds4Var2 != null ? ds4Var2.getString(0) : null);
                sb6.append(" has loading finish or null");
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                return f0Var;
            }
            List list = o3Var.A;
            ds4 ds4Var3 = (ds4) w26Var.getCustom(44);
            String str2 = "";
            if (ds4Var3 == null || (string = ds4Var3.getString(0)) == null) {
                string = "";
            }
            list.set(i17, string);
            yi.j jVarA = pe2.d.f326752a.a();
            ds4 ds4Var4 = (ds4) w26Var.getCustom(44);
            if (ds4Var4 != null && (string2 = ds4Var4.getString(0)) != null) {
                str2 = string2;
            }
            String str3 = o3Var.f361131v;
            this.f361042d = 1;
            obj = ((cy0.m) jVarA).h(str2, str3, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PAGFile pAGFile = (PAGFile) obj;
        String str4 = o3Var.f361131v;
        StringBuilder sb7 = new StringBuilder();
        ds4 ds4Var5 = (ds4) w26Var.getCustom(44);
        sb7.append(ds4Var5 != null ? ds4Var5.getString(0) : null);
        sb7.append(" loading finish. ");
        sb7.append(pAGFile);
        com.tencent.mm.sdk.platformtools.m2.j(str4, sb7.toString(), null);
        if (pAGFile != null) {
            PAGView pAGView = this.f361046h;
            pAGView.setComposition(pAGFile);
            PAGComposition composition = pAGView.getComposition();
            if ((composition != null ? composition.duration() : 0L) / 1000 != 0) {
                pAGView.setProgress(o3Var.f361134y / r5);
                o3Var.C.set(i17, new Double(pAGView.getProgress()));
                pAGView.flush();
            }
        }
        return f0Var;
    }
}
