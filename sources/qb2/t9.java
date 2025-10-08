package qb2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.bl2;
import wq4.cl2;
import wq4.hj0;

/* loaded from: classes9.dex */
public final class t9 {

    /* renamed from: a */
    public final r9 f334958a;

    /* renamed from: b */
    public final FinderObject f334959b;

    /* renamed from: c */
    public long f334960c;

    /* renamed from: d */
    public final Map f334961d;

    public t9(r9 poll, FinderObject finderObject, int i16, kotlin.jvm.internal.i iVar) {
        finderObject = (i16 & 2) != 0 ? null : finderObject;
        kotlin.jvm.internal.o.g(poll, "poll");
        this.f334958a = poll;
        this.f334959b = finderObject;
        this.f334961d = new LinkedHashMap();
    }

    public final List a(Integer num) {
        r9 r9Var;
        FinderObject finderObject;
        String str;
        String str2;
        int i16;
        String str3;
        hj0 hj0Var;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((LinkedHashMap) this.f334961d).entrySet().iterator();
        int i17 = 1;
        int i18 = 1;
        while (true) {
            boolean zHasNext = it.hasNext();
            r9Var = this.f334958a;
            finderObject = this.f334959b;
            if (!zHasNext) {
                break;
            }
            s9 s9Var = (s9) ((Map.Entry) it.next()).getValue();
            hj0 hj0Var2 = new hj0();
            if (finderObject != null) {
                hj0Var2.set(0, Long.valueOf(finderObject.getId()));
                hj0Var2.set(i17, finderObject.getUsername());
                hj0Var2.set(2, finderObject.getSessionBuffer());
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                hj0Var2.set(5, Integer.valueOf(objectDesc != null ? objectDesc.getMediaType() : 0));
            }
            cl2 cl2Var = new cl2();
            cl2Var.set(0, s9Var.f334910a.f335121a);
            arrayList2.add(cl2Var);
            bl2 bl2Var = new bl2();
            if (finderObject != null) {
                str2 = finderObject + ".id";
            } else {
                str2 = null;
            }
            bl2Var.set(0, str2);
            bl2Var.set(2, r9Var.f334871b);
            bl2Var.set(3, r9Var.f334870a);
            bl2Var.set(4, Integer.valueOf(i18));
            bl2Var.set(5, new LinkedList(arrayList2));
            bl2Var.set(7, String.valueOf(s9Var.f334911b));
            bl2Var.set(9, String.valueOf(this.f334960c));
            bl2Var.set(1, Integer.valueOf(num != null ? num.intValue() : 0));
            hj0Var2.set(3, String.valueOf(yh.l0.a(ph5.c1.j(new oh5.l("feedActionType", 47), new oh5.l("strValue", bl2Var.toJSON().toString())))));
            arrayList.add(hj0Var2);
            if (s9Var.f334913d.isEmpty()) {
                hj0Var = null;
            } else {
                cl2 cl2Var2 = (cl2) ph5.n0.g0(arrayList2);
                int iOrdinal = s9Var.f334910a.f335123c.ordinal();
                if (iOrdinal != 0) {
                    i16 = 1;
                    if (iOrdinal == 1) {
                        List list = s9Var.f334913d;
                        ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
                        Iterator it5 = list.iterator();
                        while (it5.hasNext()) {
                            arrayList3.add(((y9) it5.next()).f335162a);
                        }
                        cl2Var2.set(3, new LinkedList(arrayList3));
                        i16 = 1;
                    }
                } else {
                    i16 = 1;
                    cl2Var2.set(1, ((y9) ph5.n0.V(s9Var.f334913d)).f335162a);
                }
                hj0 hj0Var3 = new hj0();
                if (finderObject != null) {
                    hj0Var3.set(0, Long.valueOf(finderObject.getId()));
                    hj0Var3.set(i16, finderObject.getUsername());
                    hj0Var3.set(2, finderObject.getSessionBuffer());
                    FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
                    hj0Var3.set(5, Integer.valueOf(objectDesc2 != null ? objectDesc2.getMediaType() : 0));
                }
                bl2 bl2Var2 = new bl2();
                if (finderObject != null) {
                    str3 = finderObject + ".id";
                } else {
                    str3 = null;
                }
                bl2Var2.set(0, str3);
                bl2Var2.set(2, r9Var.f334871b);
                bl2Var2.set(3, r9Var.f334870a);
                bl2Var2.set(4, Integer.valueOf(i18));
                bl2Var2.set(5, new LinkedList(arrayList2));
                bl2Var2.set(7, String.valueOf(s9Var.f334911b));
                bl2Var2.set(8, String.valueOf(s9Var.f334912c));
                bl2Var2.set(9, String.valueOf(this.f334960c));
                bl2Var2.set(1, Integer.valueOf(num != null ? num.intValue() : 0));
                hj0Var3.set(3, String.valueOf(yh.l0.a(ph5.c1.j(new oh5.l("feedActionType", 48), new oh5.l("strValue", bl2Var2.toJSON().toString())))));
                hj0Var = hj0Var3;
            }
            if (hj0Var != null) {
                arrayList.add(hj0Var);
            }
            i18++;
            i17 = 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i19 = i18 - 1;
        hj0 hj0Var4 = new hj0();
        if (finderObject != null) {
            hj0Var4.set(0, Long.valueOf(finderObject.getId()));
            hj0Var4.set(1, finderObject.getUsername());
            hj0Var4.set(2, finderObject.getSessionBuffer());
            FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
            hj0Var4.set(5, Integer.valueOf(objectDesc3 != null ? objectDesc3.getMediaType() : 0));
        }
        bl2 bl2Var3 = new bl2();
        if (finderObject != null) {
            str = finderObject + ".id";
        } else {
            str = null;
        }
        bl2Var3.set(0, str);
        bl2Var3.set(2, r9Var.f334871b);
        bl2Var3.set(3, r9Var.f334870a);
        bl2Var3.set(4, Integer.valueOf(i19));
        bl2Var3.set(5, new LinkedList(arrayList2));
        bl2Var3.set(9, String.valueOf(this.f334960c));
        bl2Var3.set(10, String.valueOf(jCurrentTimeMillis));
        bl2Var3.set(1, Integer.valueOf(num != null ? num.intValue() : 0));
        hj0Var4.set(3, String.valueOf(yh.l0.a(ph5.c1.j(new oh5.l("feedActionType", 118), new oh5.l("strValue", bl2Var3.toJSON().toString())))));
        arrayList.add(hj0Var4);
        return arrayList;
    }

    public final void b(x9 question, Iterable response) {
        kotlin.jvm.internal.o.g(question, "question");
        kotlin.jvm.internal.o.g(response, "response");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f334961d;
        String str = question.f335122b;
        s9 s9Var = (s9) linkedHashMap.get(str);
        if (s9Var != null) {
            s9Var.f334913d = ph5.n0.Q0(response);
            return;
        }
        throw new IllegalStateException("Question activity not found. " + question.f335121a + ", " + str);
    }

    public final void c(x9 question) {
        kotlin.jvm.internal.o.g(question, "question");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f334961d;
        String str = question.f335122b;
        s9 s9Var = (s9) linkedHashMap.get(str);
        if (s9Var != null) {
            s9Var.f334912c = System.currentTimeMillis();
            return;
        }
        throw new IllegalStateException("Question activity not found. " + question.f335121a + ", " + str);
    }

    public final void d(x9 question) {
        kotlin.jvm.internal.o.g(question, "question");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = this.f334961d;
        if (map.isEmpty()) {
            this.f334960c = jCurrentTimeMillis;
        }
        map.put(question.f335122b, new s9(question, jCurrentTimeMillis));
    }
}
