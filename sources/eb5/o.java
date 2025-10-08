package eb5;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f220302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f220302d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        p pVar = this.f220302d;
        if (pVar.f220306b) {
            arrayList.add("containerSize");
        }
        if (pVar.f220307c) {
            arrayList.add("contentSize");
        }
        if (pVar.f220308d) {
            arrayList.add("contentOriginSize");
        }
        if (pVar.f220309e) {
            arrayList.add("rotation");
        }
        if (pVar.f220310f) {
            arrayList.add("contentScale");
        }
        if (pVar.f220311g) {
            arrayList.add("alignment");
        }
        if (pVar.f220312h) {
            arrayList.add("rtlLayoutDirection");
        }
        if (pVar.f220313i) {
            arrayList.add("readMode");
        }
        if (pVar.f220314j) {
            arrayList.add("scalesCalculator");
        }
        if (pVar.f220315k) {
            arrayList.add("limitOffsetWithinBaseVisibleRect");
        }
        if (pVar.f220316l) {
            arrayList.add("containerWhitespaceMultiple");
        }
        if (pVar.f220317m) {
            arrayList.add("containerWhitespace");
        }
        return ph5.n0.e0(ph5.n0.Q0(arrayList), null, null, null, 0, null, null, 63, null);
    }
}
