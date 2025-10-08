package fv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;

/* loaded from: classes10.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureEditorContainer f233806d;

    public a(CaptureEditorContainer captureEditorContainer) {
        this.f233806d = captureEditorContainer;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r24) {
        /*
            r23 = this;
            r6 = r23
            java.lang.String r0 = "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r24
            r4.add(r5)
            java.lang.Object[] r5 = r4.toArray()
            r4.clear()
            r4 = r23
            ie0.a.b(r0, r1, r2, r3, r4, r5)
            r7 = 10
            com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer r0 = r6.f233806d
            com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter r1 = r0.f93153f
            r2 = 0
            if (r1 == 0) goto Lb3
            long r8 = r1.f93041d
            r10 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            int r1 = r1.G
            r22 = r1
            com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter.b(r7, r8, r10, r12, r14, r16, r18, r20, r21, r22)
            vu1.c r1 = r0.getPresenter()
            r3 = 0
            if (r1 == 0) goto L92
            av1.v r1 = (av1.v) r1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "removeBg "
            r4.<init>(r5)
            boolean r5 = r1.f9601k
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "MicroMsg.EditorPresenter"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r2)
            yu1.b r2 = r1.f9603m
            boolean r2 = r2.f439726g
            if (r2 != 0) goto L66
            goto L92
        L66:
            vu1.d r2 = r1.f9592b
            com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView r4 = r2.getF93155h()
            r5 = 1
            if (r4 == 0) goto L7d
            h63.j r4 = r4.f93084o
            if (r4 == 0) goto L78
            boolean r4 = r4.e()
            goto L79
        L78:
            r4 = r3
        L79:
            if (r4 != r5) goto L7d
            r4 = r5
            goto L7e
        L7d:
            r4 = r3
        L7e:
            if (r4 == 0) goto L92
            boolean r3 = r1.f9601k
            r3 = r3 ^ r5
            r1.f9601k = r3
            com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView r2 = r2.getF93155h()
            if (r2 == 0) goto L90
            boolean r3 = r1.f9601k
            r2.setRemoveBackground(r3)
        L90:
            boolean r3 = r1.f9601k
        L92:
            android.view.View r1 = r0.f93159o
            r1.setSelected(r3)
            boolean r1 = r1.isSelected()
            if (r1 == 0) goto La0
            android.graphics.drawable.Drawable r1 = r0.f93166v
            goto La2
        La0:
            android.graphics.drawable.Drawable r1 = r0.f93167w
        La2:
            android.widget.ImageView r0 = r0.f93162r
            r0.setImageDrawable(r1)
            java.lang.String r0 = "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer$1"
            java.lang.String r1 = "android/view/View$OnClickListener"
            java.lang.String r2 = "onClick"
            java.lang.String r3 = "(Landroid/view/View;)V"
            ie0.a.h(r6, r0, r1, r2, r3)
            return
        Lb3:
            java.lang.String r0 = "reporter"
            kotlin.jvm.internal.o.o(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: fv1.a.onClick(android.view.View):void");
    }
}
