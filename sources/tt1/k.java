package tt1;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d */
    public Object f366950d;

    /* renamed from: e */
    public int f366951e;

    /* renamed from: f */
    public final /* synthetic */ n f366952f;

    /* renamed from: g */
    public final /* synthetic */ h0 f366953g;

    /* renamed from: h */
    public final /* synthetic */ f0 f366954h;

    /* renamed from: i */
    public final /* synthetic */ f0 f366955i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar, h0 h0Var, f0 f0Var, f0 f0Var2, Continuation continuation) {
        super(2, continuation);
        this.f366952f = nVar;
        this.f366953g = h0Var;
        this.f366954h = f0Var;
        this.f366955i = f0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f366952f, this.f366953g, this.f366954h, this.f366955i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f366951e;
        h0 h0Var = this.f366953g;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String strB = q7.b("emoji-editor");
            if (!w6.k(strB) && !w6.v(strB)) {
                m2.e("MicroMsg.EmoticonCustomCreatePreprocessLogic", "Failed to create emoji temp directory: " + strB, null);
                return f0Var;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strB);
            sb6.append('/');
            n nVar = this.f366952f;
            sb6.append(z2.a(nVar.f366964a));
            sb6.append("-preprocessd-");
            g gVar = nVar.f366965b;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(gVar.f366939a.left);
            sb7.append('-');
            sb7.append(gVar.f366939a.right);
            sb7.append('-');
            sb7.append(gVar.f366939a.top);
            sb7.append('-');
            sb7.append(gVar.f366939a.bottom);
            sb7.append('-');
            sb7.append(gVar.f366940b);
            sb6.append(sb7.toString());
            string = sb6.toString();
            if (w6.k(string)) {
                h0Var.f292782d = string;
                return f0Var;
            }
            if (!w6.e(string)) {
                m2.e("MicroMsg.EmoticonCustomCreatePreprocessLogic", "Failed to create emoji output file: " + string, null);
                return f0Var;
            }
            n nVar2 = this.f366952f;
            String str = nVar2.f366964a;
            Size size = new Size(this.f366954h.f292775d, this.f366955i.f292775d);
            Rect rect = nVar.f366965b.f366939a;
            Range range = new Range(new Integer(0), new Integer(nVar.f366966c));
            this.f366950d = string;
            this.f366951e = 1;
            objA = n.a(nVar2, str, string, size, rect, range, this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) this.f366950d;
            ResultKt.throwOnFailure(obj);
            string = str2;
            objA = obj;
        }
        if (!((Boolean) objA).booleanValue()) {
            return f0Var;
        }
        h0Var.f292782d = string;
        return f0Var;
    }
}
