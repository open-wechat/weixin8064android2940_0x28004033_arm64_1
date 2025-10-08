package com.tencent.mm.ui.chatting.viewitems;

import java.util.Map;

/* loaded from: classes7.dex */
public class cm {

    /* renamed from: a, reason: collision with root package name */
    public String f190733a;

    /* renamed from: b, reason: collision with root package name */
    public String f190734b;

    /* renamed from: c, reason: collision with root package name */
    public long f190735c;

    /* renamed from: d, reason: collision with root package name */
    public String f190736d;

    /* renamed from: e, reason: collision with root package name */
    public int f190737e;

    /* renamed from: f, reason: collision with root package name */
    public String f190738f;

    /* renamed from: g, reason: collision with root package name */
    public String f190739g;

    /* renamed from: h, reason: collision with root package name */
    public int f190740h;

    public static cm a(Map map) {
        cm cmVar = new cm();
        cmVar.f190733a = (String) map.get(".msg.appmsg.mmreader.category.item.title");
        cmVar.f190734b = (String) map.get(".msg.appmsg.mmreader.category.item.url");
        cmVar.f190739g = (String) map.get(".msg.appmsg.mmreader.category.item.native_url");
        cmVar.f190735c = com.tencent.mm.sdk.platformtools.x8.U((String) map.get(".msg.appmsg.mmreader.category.item.pub_time"), 0L);
        com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.category.item.itemshowtype"), 0);
        cmVar.f190736d = (String) map.get(".msg.appmsg.template_id");
        cmVar.f190737e = ChattingItemDyeingTemplate.Q0(map);
        String str = (String) map.get(".msg.appmsg.mmreader.template_header.title");
        if (str == null) {
            str = "";
        }
        cmVar.f190738f = str;
        cmVar.f190740h = ChattingItemDyeingTemplate.O0(map);
        return cmVar;
    }
}
