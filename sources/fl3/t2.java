package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerKeyboardEmojiInputDemoUI;

/* loaded from: classes.dex */
public final class t2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerKeyboardEmojiInputDemoUI f231483d;

    public t2(RepairerKeyboardEmojiInputDemoUI repairerKeyboardEmojiInputDemoUI) {
        this.f231483d = repairerKeyboardEmojiInputDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231483d.finish();
        return true;
    }
}
