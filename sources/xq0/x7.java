package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f426822d;

    /* renamed from: e, reason: collision with root package name */
    public int f426823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426824f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ oh5.l f426825g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ oh5.l f426826h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f426827i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f426828m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(ShootComposingPluginLayout shootComposingPluginLayout, oh5.l lVar, oh5.l lVar2, List list, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f426824f = shootComposingPluginLayout;
        this.f426825g = lVar;
        this.f426826h = lVar2;
        this.f426827i = list;
        this.f426828m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x7(this.f426824f, this.f426825g, this.f426826h, this.f426827i, this.f426828m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xq0.x7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
