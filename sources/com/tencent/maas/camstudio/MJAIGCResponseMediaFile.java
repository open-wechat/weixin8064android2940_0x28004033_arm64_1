package com.tencent.maas.camstudio;

import com.tencent.maas.base.Rect2;

/* loaded from: classes6.dex */
public class MJAIGCResponseMediaFile {

    /* renamed from: a */
    public final MJAIGCServiceMediaFile f29358a;

    /* renamed from: b */
    public final Rect2 f29359b;

    public MJAIGCResponseMediaFile(MJAIGCServiceMediaFile mJAIGCServiceMediaFile, Rect2 rect2) {
        this.f29358a = mJAIGCServiceMediaFile;
        this.f29359b = rect2;
    }

    public Rect2 getFrameRect() {
        return this.f29359b;
    }

    public MJAIGCServiceMediaFile getMediaFile() {
        return this.f29358a;
    }
}
