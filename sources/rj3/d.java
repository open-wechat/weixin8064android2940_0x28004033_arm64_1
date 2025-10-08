package rj3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.ui.editor.music.MusicPickerComponentLayout;
import di5.l;
import kotlin.jvm.internal.o;
import nj3.h;

/* loaded from: classes6.dex */
public final class d extends h {

    /* renamed from: o */
    public final MusicPickerComponentLayout f346606o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, MusicPickerComponentLayout contentView, int i16) {
        super(context, i16);
        o.g(context, "context");
        o.g(contentView, "contentView");
        this.f346606o = contentView;
    }

    @Override // nj3.c
    public gj3.c a() {
        return new gj3.b(this.f311867d, 0, 2, null);
    }

    @Override // nj3.c
    public void b() {
    }

    @Override // nj3.h
    public MusicPickerComponentLayout c() {
        return this.f346606o;
    }

    @Override // nj3.h, com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView
    public void setOnVisibleChangeCallback(l lVar) {
        this.f311875i = new c(lVar, this);
    }
}
