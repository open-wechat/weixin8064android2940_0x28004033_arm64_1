package eq;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f223034a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f223035b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedList f223036c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f223037d;

    public b(d dVar, boolean z16, LinkedList linkedList, n nVar) {
        this.f223034a = dVar;
        this.f223035b = z16;
        this.f223036c = linkedList;
        this.f223037d = nVar;
    }

    @Override // eq.n
    public void a(List emojiList, q wordInfo) {
        kotlin.jvm.internal.o.g(emojiList, "emojiList");
        kotlin.jvm.internal.o.g(wordInfo, "wordInfo");
        Object next = null;
        m2.j("MicroMsg.IEmojiSuggest", "onResult: remote " + emojiList.size(), null);
        d dVar = this.f223034a;
        if (dVar.f223033e) {
            boolean z16 = this.f223035b;
            LinkedList linkedList = this.f223036c;
            if (z16) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : linkedList) {
                    if (((p) obj).f223064a.field_catalog == 81) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : linkedList) {
                    if (((p) obj2).f223064a.field_catalog != 81) {
                        arrayList2.add(obj2);
                    }
                }
                LinkedList linkedList2 = new LinkedList(emojiList);
                linkedList2.addAll(linkedList);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : linkedList2) {
                    if (((p) obj3).f223064a.field_lastUseTime != 0) {
                        arrayList3.add(obj3);
                    }
                }
                Iterator it = arrayList3.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long j16 = ((p) next).f223064a.field_lastUseTime;
                        do {
                            Object next2 = it.next();
                            long j17 = ((p) next2).f223064a.field_lastUseTime;
                            if (j16 < j17) {
                                next = next2;
                                j16 = j17;
                            }
                        } while (it.hasNext());
                    }
                }
                p pVar = (p) next;
                if (pVar != null) {
                    pVar.f223065b.f223063d = 1;
                    dVar.f223043h.add(pVar);
                }
                d.a(dVar, dVar.f223043h, arrayList);
                d.a(dVar, dVar.f223043h, emojiList);
                d.a(dVar, dVar.f223043h, arrayList2);
            } else {
                Iterator it5 = linkedList.iterator();
                if (it5.hasNext()) {
                    next = it5.next();
                    if (it5.hasNext()) {
                        long j18 = ((p) next).f223064a.field_lastUseTime;
                        do {
                            Object next3 = it5.next();
                            long j19 = ((p) next3).f223064a.field_lastUseTime;
                            if (j18 < j19) {
                                next = next3;
                                j18 = j19;
                            }
                        } while (it5.hasNext());
                    }
                }
                p pVar2 = (p) next;
                if (pVar2 != null) {
                    pVar2.f223065b.f223063d = 1;
                    dVar.f223043h.add(pVar2);
                }
                d.a(dVar, dVar.f223043h, linkedList);
                d.a(dVar, dVar.f223043h, emojiList);
            }
            n nVar = this.f223037d;
            if (nVar != null) {
                nVar.a(dVar.f223043h, wordInfo);
            }
            f fVar = f.f223045a;
            LinkedList emojiList2 = dVar.f223043h;
            kotlin.jvm.internal.o.g(emojiList2, "emojiList");
            if (!emojiList2.isEmpty()) {
                int size = emojiList2.size();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : emojiList2) {
                    if (((p) obj4).f223065b.f223060a == 0) {
                        arrayList4.add(obj4);
                    }
                }
                int size2 = arrayList4.size();
                fVar.a(1);
                if (size <= 2) {
                    fVar.a(2);
                } else if (size <= 5) {
                    fVar.a(3);
                } else if (size <= 10) {
                    fVar.a(4);
                } else if (size <= 50) {
                    fVar.a(5);
                } else {
                    fVar.a(9);
                }
                if (size2 > 0) {
                    fVar.a(11);
                    if (size2 <= 2) {
                        fVar.a(12);
                        return;
                    }
                    if (size2 <= 5) {
                        fVar.a(13);
                        return;
                    }
                    if (size2 <= 10) {
                        fVar.a(14);
                    } else if (size2 <= 50) {
                        fVar.a(15);
                    } else {
                        fVar.a(19);
                    }
                }
            }
        }
    }
}
