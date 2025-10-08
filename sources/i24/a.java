package i24;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;

/* loaded from: classes6.dex */
public final class a extends androidx.appcompat.app.i0 {

    /* renamed from: f */
    public final StoryCommentInputView f266370f;

    /* renamed from: g */
    public final ViewGroup.LayoutParams f266371g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context, R.style.f1);
        kotlin.jvm.internal.o.g(context, "context");
        this.f266370f = new StoryCommentInputView(context, null);
        this.f266371g = new ViewGroup.LayoutParams(-1, -1);
        v(1);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f266370f.getClass();
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        setContentView(this.f266370f, this.f266371g);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(67108864);
            window.setLayout(-1, -1);
            window.setSoftInputMode(36);
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        this.f266370f.requestFocus();
    }
}
