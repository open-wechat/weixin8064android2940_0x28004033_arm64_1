package ks0;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import di5.l;
import di5.p;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;

/* loaded from: classes6.dex */
public final class e implements os0.f {

    /* renamed from: a */
    public final Context f293849a;

    /* renamed from: b */
    public final di5.a f293850b;

    /* renamed from: c */
    public final p f293851c;

    /* renamed from: d */
    public final l f293852d;

    /* renamed from: e */
    public final f f293853e;

    /* renamed from: f */
    public final EditorAudioView.a f293854f;

    /* renamed from: g */
    public final String f293855g;

    /* renamed from: h */
    public int f293856h;

    /* renamed from: i */
    public AudioCacheInfo f293857i;

    /* renamed from: j */
    public final g f293858j;

    public e(Context context, di5.a createMusicPickerComponentLayout, p pVar, l lVar, f fVar, EditorAudioView.a aVar) {
        o.g(context, "context");
        o.g(createMusicPickerComponentLayout, "createMusicPickerComponentLayout");
        this.f293849a = context;
        this.f293850b = createMusicPickerComponentLayout;
        this.f293851c = pVar;
        this.f293852d = lVar;
        this.f293853e = fVar;
        this.f293854f = aVar;
        this.f293855g = "MicroMsg.MusicPickerBehaviorHolder";
        this.f293858j = h.b(i.f319905f, new d(this));
    }
}
