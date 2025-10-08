package x2;

import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.PriorityQueue;

/* loaded from: classes12.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CharSequence f419482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextPaint f419483e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(CharSequence charSequence, TextPaint textPaint) {
        super(0);
        this.f419482d = charSequence;
        this.f419483e = textPaint;
    }

    @Override // di5.a
    public Object invoke() {
        CharSequence text = this.f419482d;
        kotlin.jvm.internal.o.g(text, "text");
        TextPaint paint = this.f419483e;
        kotlin.jvm.internal.o.g(paint, "paint");
        BreakIterator lineInstance = BreakIterator.getLineInstance(paint.getTextLocale());
        int i16 = 0;
        lineInstance.setText(new a(text, 0, text.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new h$$a());
        int next = lineInstance.next();
        while (true) {
            int i17 = i16;
            i16 = next;
            if (i16 == -1) {
                break;
            }
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new oh5.l(Integer.valueOf(i17), Integer.valueOf(i16)));
            } else {
                oh5.l lVar = (oh5.l) priorityQueue.peek();
                if (lVar != null && ((Number) lVar.f319908e).intValue() - ((Number) lVar.f319907d).intValue() < i16 - i17) {
                    priorityQueue.poll();
                    priorityQueue.add(new oh5.l(Integer.valueOf(i17), Integer.valueOf(i16)));
                }
            }
            next = lineInstance.next();
        }
        Iterator it = priorityQueue.iterator();
        float fMax = 0.0f;
        while (it.hasNext()) {
            oh5.l lVar2 = (oh5.l) it.next();
            fMax = Math.max(fMax, Layout.getDesiredWidth(text, ((Number) lVar2.f319907d).intValue(), ((Number) lVar2.f319908e).intValue(), paint));
        }
        return Float.valueOf(fMax);
    }
}
