package et2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import nt0.kc;
import oh5.f0;
import org.json.JSONObject;
import wq4.f2;
import wq4.g2;
import wq4.h2;

/* loaded from: classes4.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f223879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f223880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f223881f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f223882g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f223883h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j16, x xVar, h2 h2Var, long j17, Continuation continuation) {
        super(2, continuation);
        this.f223880e = j16;
        this.f223881f = xVar;
        this.f223882g = h2Var;
        this.f223883h = j17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f223880e, this.f223881f, this.f223882g, this.f223883h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        Object objPrevious;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223879d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f223879d = 1;
            if (j1.b(this.f223880e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        x xVar = this.f223881f;
        AppCompatActivity activity = xVar.f223884d.getActivity();
        if ((activity.isFinishing() || activity.isDestroyed()) ? false : true) {
            g2 g2Var = this.f223882g.f400473d;
            ((ps0.f) xVar.a()).getClass();
            y2 y2Var = ps0.f.f330435b;
            if (g2Var == null) {
                String strV = rg0.j1.u().d().v(y2Var, "");
                g2 g2Var2 = new g2();
                kotlin.jvm.internal.o.d(strV);
                ur0.b.a(g2Var2, strV);
                g2Var = g2Var2;
            }
            LinkedList models = g2Var.f399570d;
            kotlin.jvm.internal.o.f(models, "models");
            ListIterator listIterator = models.listIterator(models.size());
            while (true) {
                boolean zHasPrevious = listIterator.hasPrevious();
                j16 = this.f223883h;
                if (!zHasPrevious) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (((f2) objPrevious).f398710d == j16) {
                    break;
                }
            }
            f2 f2Var = (f2) objPrevious;
            LinkedList linkedList = g2Var.f399570d;
            if (f2Var == null) {
                f2Var = new f2();
                f2Var.f398710d = j16;
                linkedList.add(f2Var);
            }
            long jC = kc.c();
            LinkedList linkedList2 = f2Var.f398711e;
            if (linkedList2 != null) {
                linkedList2.add(Long.valueOf(jC));
            }
            JSONObject jSONObject = new JSONObject();
            try {
                oy0.f.f323081a.d(jSONObject, "models", linkedList, false);
            } catch (Exception unused) {
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            rg0.j1.u().d().x(y2Var, string);
            m2.j("MicroMsg.MaasActivityTemplateTipServiceImpl", "markShowActivityTemplateTip: type=" + j16 + ", nowTime=" + jC, null);
            ((ps0.f) xVar.a()).a(fs0.m.f232995e);
        }
        return f0.f319900a;
    }
}
