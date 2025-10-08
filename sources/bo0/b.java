package bo0;

import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.ASRProcessor;
import com.tencent.maas.moviecomposing.ASRSegmentationInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.r6;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import ph5.z;
import wk5.i0;
import wk5.n0;

/* loaded from: classes6.dex */
public final class b implements a {

    /* renamed from: a */
    public final r4 f17161a;

    /* renamed from: b */
    public ASRProcessor f17162b;

    public b(r4 mmkey) {
        o.g(mmkey, "mmkey");
        this.f17161a = mmkey;
    }

    @Override // bo0.a
    public synchronized void a() {
        ASRProcessor aSRProcessor = this.f17162b;
        if (aSRProcessor != null) {
            aSRProcessor.e();
        }
        ASRProcessor aSRProcessor2 = this.f17162b;
        if (aSRProcessor2 != null) {
            aSRProcessor2.d();
        }
        this.f17162b = null;
    }

    public final HashMap b(r6 r6Var, List list) {
        r6[] r6VarArrE;
        Object next;
        HashMap map = new HashMap();
        if (r6Var.m() && r6Var.w() && (r6VarArrE = r6Var.E()) != null) {
            for (r6 r6Var2 : r6VarArrE) {
                String name = r6Var2.getName();
                o.f(name, "getName(...)");
                if (!n0.y(name, "__MACOSX", false)) {
                    if (r6Var2.w()) {
                        map.putAll(b(r6Var2, list));
                    } else if (r6Var2.x()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            String name2 = r6Var2.getName();
                            o.f(name2, "getName(...)");
                            if (i0.w(name2, (String) next, false)) {
                                break;
                            }
                        }
                        String str = (String) next;
                        if (str != null) {
                            map.put(str, r6Var2);
                        }
                        r6Var2.getName();
                    }
                }
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:273:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x033a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.maas.moviecomposing.ASRProcessor c() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1185
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bo0.b.c():com.tencent.maas.moviecomposing.ASRProcessor");
    }

    public synchronized Boolean d(ByteBuffer t16) {
        Object objM311constructorimpl;
        ASRSegmentationInfo aSRSegmentationInfo;
        MJTimeRange mJTimeRange;
        o.g(t16, "t");
        ASRProcessor aSRProcessor = this.f17162b;
        Boolean boolValueOf = aSRProcessor != null ? Boolean.valueOf(aSRProcessor.b()) : null;
        m2.j("SubtitleLocalARSApi", "process: isResourcesReady " + boolValueOf, null);
        if (!o.b(boolValueOf, Boolean.TRUE)) {
            return Boolean.FALSE;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ASRProcessor aSRProcessor2 = this.f17162b;
            boolean z16 = false;
            if (aSRProcessor2 != null && (aSRSegmentationInfo = (ASRSegmentationInfo) z.L(aSRProcessor2.c(t16))) != null && (mJTimeRange = aSRSegmentationInfo.f29810a) != null && mJTimeRange.isValid()) {
                z16 = true;
            }
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(z16));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("SubtitleLocalARSApi", "SubtitleLocalARSApi process: ", thM314exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = bool;
        }
        return (Boolean) objM311constructorimpl;
    }
}
