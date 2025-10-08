package vt1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTrimView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ut1.g0;

/* loaded from: classes10.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f386044d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f386045e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f386046f;

    public p(s sVar, long j16, Bitmap bitmap) {
        this.f386044d = sVar;
        this.f386045e = j16;
        this.f386046f = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EmojiEditorTrimView emojiEditorTrimView = this.f386044d.f386050h;
        if (emojiEditorTrimView == null) {
            kotlin.jvm.internal.o.o("trimView");
            throw null;
        }
        List list = emojiEditorTrimView.F;
        boolean z16 = list instanceof Collection;
        long j16 = this.f386045e;
        if (!z16 || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(((g0) it.next()).f375589a == j16)) {
                    break;
                }
            }
        }
        int size = emojiEditorTrimView.F.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (((g0) emojiEditorTrimView.F.get(i16)).f375589a == j16) {
                ((g0) emojiEditorTrimView.F.get(i16)).f375590b = this.f386046f;
                emojiEditorTrimView.I.notifyItemChanged(i16);
            }
        }
    }
}
