package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class ql extends HashMap {
    public ql(ChattingItemDyeingTemplate chattingItemDyeingTemplate, gt gtVar) {
        put("msg_svr_id", String.valueOf(gtVar.f180291a.P0()));
        put("template_id", chattingItemDyeingTemplate.H);
        put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, chattingItemDyeingTemplate.N);
        rw0.c cVar = chattingItemDyeingTemplate.X;
        put("content", cVar.f350274f);
        put("template_type", String.valueOf(chattingItemDyeingTemplate.P));
        put("container_type", String.valueOf(chattingItemDyeingTemplate.M0()));
        put("jump_type", String.valueOf(cVar.f350275g));
        put("jump_info", cVar.f350276h);
    }
}
