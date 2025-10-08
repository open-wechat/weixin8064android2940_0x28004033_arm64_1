package fc4;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class b {
    public static final String a(RecordConfigProvider recordConfigProvider) {
        if (recordConfigProvider == null) {
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderClickTabContextId by default:", null);
            return "";
        }
        String string = recordConfigProvider.M.getString("key_click_tab_context_id", "");
        m2.j("MicroMsg.TimelineEditorModelParser", "getFinderClickTabContextId by parse:" + string, null);
        o.d(string);
        return string;
    }

    public static final String b(RecordConfigProvider recordConfigProvider) {
        if (recordConfigProvider == null) {
            m2.j("MicroMsg.TimelineEditorModelParser", "getFinderContextId by default:", null);
            return "";
        }
        String string = recordConfigProvider.M.getString("FINDER_CONTEXT_ID", "");
        m2.j("MicroMsg.TimelineEditorModelParser", "getFinderContextId by parse:" + string, null);
        o.d(string);
        return string;
    }

    public static final String c(RecordConfigProvider recordConfigProvider) {
        if (recordConfigProvider == null) {
            m2.j("MicroMsg.TimelineEditorModelParser", "getSessionId by default:", null);
            return "";
        }
        String string = recordConfigProvider.M.getString("FINDER_SESSION_ID", "");
        m2.j("MicroMsg.TimelineEditorModelParser", "getSessionId by parse:" + string, null);
        o.d(string);
        return string;
    }
}
