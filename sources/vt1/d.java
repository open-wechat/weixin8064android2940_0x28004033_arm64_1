package vt1;

import android.app.Activity;
import android.util.Range;
import android.util.Size;
import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;

/* loaded from: classes10.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f386017a;

    /* renamed from: b, reason: collision with root package name */
    public final EmojiEditorPreviewLayout f386018b;

    /* renamed from: c, reason: collision with root package name */
    public int f386019c;

    /* renamed from: d, reason: collision with root package name */
    public final i2 f386020d;

    /* renamed from: e, reason: collision with root package name */
    public Range f386021e;

    /* renamed from: f, reason: collision with root package name */
    public File f386022f;

    public d(Activity activity, EmojiEditorPreviewLayout previewLayout) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(previewLayout, "previewLayout");
        this.f386017a = activity;
        this.f386018b = previewLayout;
        this.f386020d = h3.a(new Size(0, 0));
        this.f386021e = new Range(0, 0);
    }

    public abstract View a();

    public abstract void b();

    public abstract Object c(Continuation continuation);
}
