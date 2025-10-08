package xp1;

import android.text.Spannable;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import java.util.ArrayList;
import java.util.Iterator;
import xp1.h;

/* loaded from: classes13.dex */
public abstract class m<V, C extends h> extends u<V, C> {
    @Override // xp1.u
    public final void a(WXRTEditText wXRTEditText, Object obj) {
        vp1.p paragraphsInSelection = wXRTEditText.getParagraphsInSelection();
        if (wXRTEditText.L) {
            int i16 = wXRTEditText.getSelection().f385345d;
            int i17 = paragraphsInSelection.f385345d;
            if (i16 == i17 && i17 > 1) {
                ArrayList arrayListD = d(wXRTEditText.getText(), paragraphsInSelection, r.SPAN_FLAGS);
                if (!arrayListD.isEmpty() && wXRTEditText.getLayout().getPrimaryHorizontal(wXRTEditText.getSelection().f385345d) == vp1.q.b()) {
                    Iterator it = arrayListD.iterator();
                    while (it.hasNext()) {
                        wXRTEditText.getText().removeSpan(it.next());
                    }
                    wXRTEditText.getText().insert(paragraphsInSelection.f385345d - 1, "\n");
                }
            }
        }
        f(wXRTEditText, paragraphsInSelection, obj);
        v.b(wXRTEditText, this);
    }

    @Override // xp1.u
    public final vp1.p c(WXRTEditText wXRTEditText) {
        return wXRTEditText.getParagraphsInSelection();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[SYNTHETIC] */
    @Override // xp1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList d(android.text.Spannable r17, vp1.p r18, xp1.r r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class r4 = r16.getClass()
            java.lang.reflect.Type r4 = r4.getGenericSuperclass()
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type[] r4 = r4.getActualTypeArguments()
            if (r4 != 0) goto L1d
            r1 = 0
            return r1
        L1d:
            int r5 = r4.length
            r6 = 1
            int r5 = r5 - r6
            r4 = r4[r5]
            java.lang.Class r4 = (java.lang.Class) r4
            int r5 = r2.f385345d
            int r7 = r2.f385346e
            java.lang.Object[] r4 = r1.getSpans(r5, r7, r4)
            int r5 = r4.length
            r7 = 0
            r8 = r7
        L2f:
            if (r8 >= r5) goto L91
            r9 = r4[r8]
            int r10 = r1.getSpanStart(r9)
            int r11 = r1.getSpanEnd(r9)
            int r12 = r2.f385345d
            int r13 = r2.f385346e
            int r14 = java.lang.Math.max(r10, r12)
            int r15 = java.lang.Math.min(r11, r13)
            if (r14 <= r15) goto L4c
            r15 = r19
            goto L68
        L4c:
            if (r14 >= r15) goto L51
        L4e:
            r15 = r19
            goto L66
        L51:
            if (r10 <= r12) goto L55
            if (r11 < r13) goto L4e
        L55:
            if (r12 <= r10) goto L5a
            if (r13 >= r11) goto L5a
            goto L4e
        L5a:
            xp1.r r14 = xp1.r.EXACT
            r15 = r19
            if (r15 != r14) goto L6a
            if (r10 != r12) goto L68
            if (r11 != r13) goto L68
            if (r12 != r13) goto L68
        L66:
            r10 = r6
            goto L89
        L68:
            r10 = r7
            goto L89
        L6a:
            int r10 = r1.getSpanFlags(r9)
            r10 = r10 & 51
            r13 = 18
            if (r11 != r12) goto L7f
            r11 = 34
            int[] r11 = new int[]{r11, r13}
            boolean r10 = r0.e(r10, r11)
            goto L89
        L7f:
            r11 = 17
            int[] r11 = new int[]{r11, r13}
            boolean r10 = r0.e(r10, r11)
        L89:
            if (r10 == 0) goto L8e
            r3.add(r9)
        L8e:
            int r8 = r8 + 1
            goto L2f
        L91:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: xp1.m.d(android.text.Spannable, vp1.p, xp1.r):java.util.ArrayList");
    }

    public abstract void f(WXRTEditText wXRTEditText, vp1.p pVar, Object obj);

    public void g(Spannable spannable, l lVar, o oVar) {
        oVar.b(d(spannable, lVar, r.EXACT), lVar);
    }
}
