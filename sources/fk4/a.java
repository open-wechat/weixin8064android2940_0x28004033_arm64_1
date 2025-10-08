package fk4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.emojistore.BaseEmojiStoreSearchWebViewUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class a implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ BaseEmojiStoreSearchWebViewUI f230720d;

    public a(BaseEmojiStoreSearchWebViewUI baseEmojiStoreSearchWebViewUI) {
        this.f230720d = baseEmojiStoreSearchWebViewUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/emojistore/BaseEmojiStoreSearchWebViewUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f230720d.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/ui/tools/emojistore/BaseEmojiStoreSearchWebViewUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
