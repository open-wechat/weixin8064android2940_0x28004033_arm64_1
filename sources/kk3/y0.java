package kk3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y0 f291016a = new y0();

    public final String a(String str) {
        m2.j("MicroMsg.VideoPluginNameUtil", "nameTranslate " + str, null);
        return kotlin.jvm.internal.o.b(str, ki3.i.class.getName()) ? "plugin_emoji" : kotlin.jvm.internal.o.b(str, ki3.m.class.getName()) ? "plugin_text" : kotlin.jvm.internal.o.b(str, ti3.e.class.getName()) ? "plugin_music" : kotlin.jvm.internal.o.b(str, mi3.l.class.getName()) ? "plugin_video_crop" : kotlin.jvm.internal.o.b(str, ki3.u0.class.getName()) ? "plugin_photo_crop" : kotlin.jvm.internal.o.b(str, ki3.q.class.getName()) ? "plugin_back" : kotlin.jvm.internal.o.b(str, ki3.p.class.getName()) ? "plugin_tip" : kotlin.jvm.internal.o.b(str, ki3.j.class.getName()) ? "plugin_poi" : kotlin.jvm.internal.o.b(str, ki3.f0.class.getName()) ? "plugin_menu" : kotlin.jvm.internal.o.b(str, ki3.v0.class.getName()) ? "plugin_doodle" : str;
    }
}
