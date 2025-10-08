package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.MMEditorRecordButton;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class o1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMEditorRecordButton f262220d;

    public o1(MMEditorRecordButton mMEditorRecordButton) {
        this.f262220d = mMEditorRecordButton;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMEditorRecordButton mMEditorRecordButton = this.f262220d;
        m2.j("MicroMsg.MMSightRecordButton", "on Long Press, isDispatchSimpleTap: %s, isDispatchLongPress: %s", Boolean.valueOf(mMEditorRecordButton.f146795h), Boolean.valueOf(mMEditorRecordButton.f146796i));
        if (mMEditorRecordButton.f146795h) {
            return;
        }
        mMEditorRecordButton.f146796i = true;
        mMEditorRecordButton.getClass();
    }
}
