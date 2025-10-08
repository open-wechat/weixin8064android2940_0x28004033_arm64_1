package v41;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f378231d;

    /* renamed from: e */
    public final /* synthetic */ String f378232e;

    /* renamed from: f */
    public final /* synthetic */ LinkedList f378233f;

    /* renamed from: g */
    public final /* synthetic */ t8 f378234g;

    /* renamed from: h */
    public final /* synthetic */ h0 f378235h;

    /* renamed from: i */
    public final /* synthetic */ n f378236i;

    /* renamed from: m */
    public final /* synthetic */ Context f378237m;

    /* renamed from: n */
    public final /* synthetic */ String f378238n;

    /* renamed from: o */
    public final /* synthetic */ String f378239o;

    /* renamed from: p */
    public final /* synthetic */ int f378240p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, LinkedList linkedList, t8 t8Var, h0 h0Var, n nVar, Context context, String str2, String str3, int i16, Continuation continuation) {
        super(2, continuation);
        this.f378232e = str;
        this.f378233f = linkedList;
        this.f378234g = t8Var;
        this.f378235h = h0Var;
        this.f378236i = nVar;
        this.f378237m = context;
        this.f378238n = str2;
        this.f378239o = str3;
        this.f378240p = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f378232e, this.f378233f, this.f378234g, this.f378235h, this.f378236i, this.f378237m, this.f378238n, this.f378239o, this.f378240p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:168|170|(1:317)|(2:172|(2:174|(14:176|177|315|244|(1:246)(1:247)|(1:249)(1:250)|251|252|324|253|254|260|311|312)(2:178|179))(2:180|181))(24:190|191|318|192|(3:331|194|(5:196|197|333|198|(1:200)))|238|328|239|240|313|241|(1:243)|315|244|(0)(0)|(0)(0)|251|252|324|253|254|260|311|312)|201|330|(2:203|(23:205|(4:208|209|210|206)|335|211|(2:214|212)|328|239|240|313|241|(0)|315|244|(0)(0)|(0)(0)|251|252|324|253|254|260|311|312)(2:215|216))(2:217|218)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x015e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0160, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:243:0x01bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x02d2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws org.json.JSONException, v41.c {
        /*
            Method dump skipped, instructions count: 754
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v41.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
