package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.MMEditorRecordButton;

/* loaded from: classes13.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f262215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditorRecordButton f262216e;

    public n1(MMEditorRecordButton mMEditorRecordButton, int i16) {
        this.f262216e = mMEditorRecordButton;
        this.f262215d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        super/*android.view.View*/.setVisibility(this.f262215d);
    }
}
