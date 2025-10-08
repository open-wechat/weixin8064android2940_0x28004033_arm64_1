package uk2;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public final class r1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ s1 f373823d;

    public r1(s1 s1Var) {
        this.f373823d = s1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0012  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onTextChanged(java.lang.CharSequence r20, int r21, int r22, int r23) {
        /*
            r19 = this;
            r0 = 0
            if (r20 == 0) goto L12
            int r1 = r20.length()
            r2 = 1
            if (r1 <= 0) goto Lc
            r1 = r2
            goto Ld
        Lc:
            r1 = r0
        Ld:
            if (r1 != r2) goto L12
            r1 = r19
            goto L15
        L12:
            r1 = r19
            r2 = r0
        L15:
            uk2.s1 r3 = r1.f373823d
            if (r2 == 0) goto L5e
            android.view.View r2 = r3.f373833g
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r3.add(r4)
            java.util.Collections.reverse(r3)
            java.lang.Object[] r5 = r3.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$special$$inlined$doOnTextChanged$1"
            java.lang.String r7 = "onTextChanged"
            java.lang.String r8 = "(Ljava/lang/CharSequence;III)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r2
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r3.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.setVisibility(r0)
            java.lang.String r5 = "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$special$$inlined$doOnTextChanged$1"
            java.lang.String r6 = "onTextChanged"
            java.lang.String r7 = "(Ljava/lang/CharSequence;III)V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r4 = r2
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
            goto La4
        L5e:
            android.view.View r2 = r3.f373833g
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            r4 = 8
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.add(r4)
            java.util.Collections.reverse(r3)
            java.lang.Object[] r12 = r3.toArray()
            java.lang.String r13 = "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$special$$inlined$doOnTextChanged$1"
            java.lang.String r14 = "onTextChanged"
            java.lang.String r15 = "(Ljava/lang/CharSequence;III)V"
            java.lang.String r16 = "android/view/View_EXEC_"
            java.lang.String r17 = "setVisibility"
            java.lang.String r18 = "(I)V"
            r11 = r2
            ie0.a.d(r11, r12, r13, r14, r15, r16, r17, r18)
            java.lang.Object r0 = r3.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.setVisibility(r0)
            java.lang.String r12 = "com/tencent/mm/plugin/finder/shopping/FinderLiveShoppingListSearchPage$special$$inlined$doOnTextChanged$1"
            java.lang.String r13 = "onTextChanged"
            java.lang.String r14 = "(Ljava/lang/CharSequence;III)V"
            java.lang.String r15 = "android/view/View_EXEC_"
            java.lang.String r16 = "setVisibility"
            java.lang.String r17 = "(I)V"
            r11 = r2
            ie0.a.f(r11, r12, r13, r14, r15, r16, r17)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.r1.onTextChanged(java.lang.CharSequence, int, int, int):void");
    }
}
