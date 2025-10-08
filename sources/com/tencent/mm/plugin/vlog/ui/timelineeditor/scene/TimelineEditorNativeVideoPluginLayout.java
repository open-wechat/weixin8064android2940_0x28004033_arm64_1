package com.tencent.mm.plugin.vlog.ui.timelineeditor.scene;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.timelineedit.TimelineEditor;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import dc4.u;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l65.j;
import org.json.JSONException;
import org.json.JSONObject;
import ra5.w;
import ui3.y;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorNativeVideoPluginLayout;", "Lcom/tencent/mm/plugin/vlog/ui/timelineeditor/scene/TimelineEditorBaseVideoPluginLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class TimelineEditorNativeVideoPluginLayout extends TimelineEditorBaseVideoPluginLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineEditorNativeVideoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout
    public void A() {
        super.A();
    }

    @Override // com.tencent.mm.plugin.vlog.ui.timelineeditor.scene.TimelineEditorBaseVideoPluginLayout, ui3.z
    public void l(y status, Bundle bundle) throws JSONException {
        Long lValueOf;
        EmojiInfo emojiInfo;
        u uVar;
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 40) {
            if (iOrdinal != 109) {
                super.l(status, bundle);
                return;
            }
            if (bundle == null || (emojiInfo = (EmojiInfo) bundle.getParcelable("PARAM_EDIT_EMOJI_INFO")) == null || (uVar = (u) j(u.class)) == null) {
                return;
            }
            j currentTrack = getCurrentTrack();
            lValueOf = currentTrack != null ? Long.valueOf(currentTrack.f296188c) : null;
            TimelineEditor timelineEditor = uVar.f210087g;
            String md52 = emojiInfo.getMd5();
            o.f(md52, "getMd5(...)");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("scheme", "emoji");
                jSONObject.put("emoji_md5", md52);
            } catch (Exception unused) {
            }
            String string = jSONObject.toString();
            o.f(string, "toString(...)");
            w wVarN = timelineEditor.n(string);
            if (wVarN != null) {
                if (lValueOf != null) {
                    uVar.f210087g.k(wVarN, lValueOf.longValue());
                    return;
                } else {
                    uVar.f210087g.j(wVarN, true);
                    return;
                }
            }
            return;
        }
        H();
        TimelineEditorBaseVideoPluginLayout.F(this, null, 1, null);
        if (bundle != null) {
            CharSequence charSequence = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
            int i16 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
            int i17 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
            String string2 = bundle.getString("PARAM_EDIT_TEXT_FONT");
            u uVar2 = (u) j(u.class);
            if (uVar2 != null) {
                String strValueOf = String.valueOf(charSequence);
                j currentTrack2 = getCurrentTrack();
                lValueOf = currentTrack2 != null ? Long.valueOf(currentTrack2.f296188c) : null;
                TimelineEditor timelineEditor2 = uVar2.f210087g;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("scheme", MimeTypes.BASE_TYPE_TEXT);
                    jSONObject2.put(MimeTypes.BASE_TYPE_TEXT, strValueOf);
                    jSONObject2.put("font_color", i16);
                    jSONObject2.put("bg_color", i17);
                    jSONObject2.put("font_style", string2);
                } catch (Exception unused2) {
                }
                String string3 = jSONObject2.toString();
                o.f(string3, "toString(...)");
                w wVarN2 = timelineEditor2.n(string3);
                if (wVarN2 != null) {
                    if (lValueOf != null) {
                        uVar2.f210087g.k(wVarN2, lValueOf.longValue());
                    } else {
                        uVar2.f210087g.j(wVarN2, true);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        u uVar = (u) j(u.class);
        if (uVar != null && motionEvent != null) {
            uVar.f210087g.r(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }
}
