package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class oj extends HashMap {
    public oj(ChattingItemDyeingTemplate chattingItemDyeingTemplate, com.tencent.mm.storage.i8 i8Var, Map map) {
        put("msg_svr_id", String.valueOf(i8Var.P0()));
        put("template_id", chattingItemDyeingTemplate.H);
        put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, chattingItemDyeingTemplate.N);
        rw0.c cVar = chattingItemDyeingTemplate.X;
        put("content", cVar.f350274f);
        put("template_type", String.valueOf(ChattingItemDyeingTemplate.Q0(map)));
        put("container_type", String.valueOf(chattingItemDyeingTemplate.M0()));
        put("jump_type", String.valueOf(cVar.f350275g));
        put("jump_info", cVar.f350276h);
    }
}
