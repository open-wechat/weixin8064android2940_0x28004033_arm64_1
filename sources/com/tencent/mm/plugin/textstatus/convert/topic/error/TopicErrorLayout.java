package com.tencent.mm.plugin.textstatus.convert.topic.error;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s44.s0;
import t54.a0;
import tf1.a;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\b\u0007\u0010\bB%\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b\u0007\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/convert/topic/error/TopicErrorLayout;", "Landroid/widget/LinearLayout;", "Ls44/s0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class TopicErrorLayout extends LinearLayout implements s0 {
    public TopicErrorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String strA = a.a();
        o.f(strA, "username(...)");
        new a0(strA, this, null, 4, null);
        setOrientation(1);
    }

    @Override // s44.s0
    public void f3(String str) {
        m2.j("MicroMsg.TopicErrorLayout", "update updateByStatusId:" + str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // s44.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o2(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "update username:"
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.TopicErrorLayout"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            if (r10 == 0) goto L23
            java.lang.String r0 = tf1.a.a()
            boolean r10 = r10.equals(r0)
            r0 = 1
            if (r10 != r0) goto L23
            goto L24
        L23:
            r0 = 0
        L24:
            if (r0 == 0) goto L37
            kotlinx.coroutines.x0 r3 = kotlinx.coroutines.y0.b()
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            r5 = 0
            g54.d r6 = new g54.d
            r6.<init>(r9, r2)
            r7 = 2
            r8 = 0
            kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.convert.topic.error.TopicErrorLayout.o2(java.lang.String):void");
    }

    public TopicErrorLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        String strA = a.a();
        o.f(strA, "username(...)");
        new a0(strA, this, null, 4, null);
        setOrientation(1);
    }
}
