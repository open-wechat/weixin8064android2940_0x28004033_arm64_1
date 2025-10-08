package rq0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f348162d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348163e;

    /* renamed from: f, reason: collision with root package name */
    public Object f348164f;

    /* renamed from: g, reason: collision with root package name */
    public Object f348165g;

    /* renamed from: h, reason: collision with root package name */
    public Object f348166h;

    /* renamed from: i, reason: collision with root package name */
    public int f348167i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f348168m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c5 f348169n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Timeline f348170o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f348171p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f348172q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f348173r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(String str, c5 c5Var, Timeline timeline, AudioCacheInfo audioCacheInfo, boolean z16, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f348168m = str;
        this.f348169n = c5Var;
        this.f348170o = timeline;
        this.f348171p = audioCacheInfo;
        this.f348172q = z16;
        this.f348173r = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n3(this.f348168m, this.f348169n, this.f348170o, this.f348171p, this.f348172q, this.f348173r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06dd A[LOOP:3: B:238:0x06d7->B:240:0x06dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x07d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07fe  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0a0c  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0a3a  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0a4e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0a4f  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0a70  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0ab3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0b2a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0b2b  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0197 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x036a A[LOOP:0: B:91:0x0364->B:93:0x036a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03ce  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r48) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2946
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.n3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
