package n95;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.a1;
import vh5.l;
import wk5.n0;

/* loaded from: classes7.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public final /* synthetic */ d f309458d;

    /* renamed from: e */
    public final /* synthetic */ ConcurrentHashMap f309459e;

    /* renamed from: f */
    public final /* synthetic */ boolean f309460f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, ConcurrentHashMap concurrentHashMap, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f309458d = dVar;
        this.f309459e = concurrentHashMap;
        this.f309460f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f309458d, this.f309459e, this.f309460f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws NumberFormatException {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        ConcurrentHashMap concurrentHashMap;
        Set<Integer> setKeySet;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuffer stringBuffer = new StringBuffer();
        Map mapA = a1.a(new HashMap(), b.f309457d);
        d dVar = this.f309458d;
        Collection collectionValues = dVar.f309462b.values();
        o.f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        char c16 = '\uffff';
        while (true) {
            boolean zHasNext = it.hasNext();
            concurrentHashMap = this.f309459e;
            if (!zHasNext) {
                break;
            }
            a aVar2 = (a) it.next();
            boolean zB = o.b(aVar2.f309452a, "camera");
            String str = aVar2.f309452a;
            if (zB || o.b(str, "process") || o.b(str, "local_render")) {
                if (aVar2.a(2) && !this.f309460f) {
                    ConcurrentHashMap concurrentHashMap2 = dVar.f309463c;
                    Integer num = (Integer) concurrentHashMap2.get(str);
                    if (num == null) {
                        num = new Integer(0);
                    }
                    concurrentHashMap2.put(str, new Integer(num.intValue() + 1));
                } else if (o.b(str, "camera")) {
                    c16 = 0;
                }
            } else if (n0.A(str, "soft_decode_", false, 2, null) && concurrentHashMap != null) {
                int i16 = Integer.parseInt((String) n0.b0(aVar2.f309452a, new String[]{"_decode_"}, false, 0, 6, null).get(1));
                if (aVar2.a(2) && o.b(concurrentHashMap.get(new Integer(i16)), Boolean.FALSE)) {
                    Integer num2 = (Integer) mapA.get(new Integer(i16));
                    if (num2 != null && num2.intValue() == 2) {
                        mapA.put(new Integer(i16), new Integer(3));
                        ConcurrentHashMap concurrentHashMap3 = dVar.f309463c;
                        String str2 = "decode_" + i16;
                        Integer num3 = (Integer) dVar.f309463c.get("decode_" + i16);
                        if (num3 == null) {
                            num3 = new Integer(0);
                        }
                        concurrentHashMap3.put(str2, new Integer(num3.intValue() + 1));
                    } else {
                        mapA.put(new Integer(i16), new Integer(1));
                    }
                } else {
                    mapA.put(new Integer(i16), new Integer(0));
                }
            } else if (n0.A(str, "hw_decode_", false, 2, null) && concurrentHashMap != null) {
                int i17 = Integer.parseInt((String) n0.b0(aVar2.f309452a, new String[]{"_decode_"}, false, 0, 6, null).get(1));
                if (aVar2.a(2) && o.b(concurrentHashMap.get(new Integer(i17)), Boolean.FALSE)) {
                    Integer num4 = (Integer) mapA.get(new Integer(i17));
                    if (num4 != null && num4.intValue() == 1) {
                        mapA.put(new Integer(i17), new Integer(3));
                        ConcurrentHashMap concurrentHashMap4 = dVar.f309463c;
                        String str3 = "decode_" + i17;
                        Integer num5 = (Integer) dVar.f309463c.get("decode_" + i17);
                        if (num5 == null) {
                            num5 = new Integer(0);
                        }
                        concurrentHashMap4.put(str3, new Integer(num5.intValue() + 1));
                    } else {
                        mapA.put(new Integer(i17), new Integer(2));
                    }
                } else {
                    mapA.put(new Integer(i17), new Integer(0));
                }
            }
            Long lValueOf = Long.valueOf((System.currentTimeMillis() - aVar2.f309456e) / 1000);
            if (!(lValueOf.longValue() > 0)) {
                lValueOf = null;
            }
            long jLongValue = lValueOf != null ? lValueOf.longValue() : 1L;
            stringBuffer.append("MicroMsg.ILinkVoIP.VideoFrameTracker " + str + " succTick " + aVar2.f309453b + ", fail Tick " + aVar2.f309454c + " in " + jLongValue + " s, succ fps " + (aVar2.f309453b / jLongValue) + '\n');
            aVar2.f309453b = 0;
            aVar2.f309454c = 0;
            aVar2.f309456e = 0L;
            m2.j("MicroMsg.ILinkVoIP.VideoFrameTracker", "clear", null);
        }
        if (c16 == '\uffff') {
            ConcurrentHashMap concurrentHashMap5 = dVar.f309463c;
            Integer num6 = (Integer) concurrentHashMap5.get("camera");
            if (num6 == null) {
                num6 = new Integer(0);
            }
            concurrentHashMap5.put("camera", new Integer(num6.intValue() + 1));
            ConcurrentHashMap concurrentHashMap6 = dVar.f309463c;
            Integer num7 = (Integer) concurrentHashMap6.get("process");
            if (num7 == null) {
                num7 = new Integer(0);
            }
            concurrentHashMap6.put("process", new Integer(num7.intValue() + 1));
            ConcurrentHashMap concurrentHashMap7 = dVar.f309463c;
            Integer num8 = (Integer) concurrentHashMap7.get("local_render");
            if (num8 == null) {
                num8 = new Integer(0);
            }
            concurrentHashMap7.put("local_render", new Integer(num8.intValue() + 1));
        }
        if (concurrentHashMap != null && (setKeySet = concurrentHashMap.keySet()) != null) {
            for (Integer num9 : setKeySet) {
                if (o.b(concurrentHashMap.get(num9), Boolean.TRUE) && mapA.get(num9) == null) {
                    ConcurrentHashMap concurrentHashMap8 = dVar.f309463c;
                    String str4 = "decode_" + num9.intValue();
                    Integer num10 = (Integer) dVar.f309463c.get("decode_" + num9.intValue());
                    if (num10 == null) {
                        num10 = new Integer(0);
                    }
                    concurrentHashMap8.put(str4, new Integer(num10.intValue() + 1));
                }
            }
        }
        dVar.f309464d++;
        m2.j("MicroMsg.ILinkVoIP.VideoFrameTracker", "dump: " + ((Object) stringBuffer), null);
        return f0.f319900a;
    }
}
