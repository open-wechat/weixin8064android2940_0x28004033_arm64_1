package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class j extends f {

    /* renamed from: c */
    public static final String[] f183491c = {"CREATE TABLE IF NOT EXISTS appbrandmessage ( msgId INTEGER PRIMARY KEY, msgSvrId INTEGER , type INT, status INT, isSend INT, isShowTimer INTEGER, createTime INTEGER, talker TEXT, content TEXT, imgPath TEXT, reserved TEXT, lvbuffer BLOB, transContent TEXT, transBrandWording TEXT ) ", "CREATE INDEX IF NOT EXISTS  appbrandmessageSvrIdIndex ON appbrandmessage ( msgSvrId )", "CREATE INDEX IF NOT EXISTS  appbrandmessageTalkerIndex ON appbrandmessage ( talker )", "CREATE INDEX IF NOT EXISTS  appbrandmessageTalerStatusIndex ON appbrandmessage ( talker,status )", "CREATE INDEX IF NOT EXISTS  appbrandmessageCreateTimeIndex ON appbrandmessage ( createTime )", "CREATE INDEX IF NOT EXISTS  appbrandmessageCreateTaklerTimeIndex ON appbrandmessage ( talker,createTime )", "CREATE INDEX IF NOT EXISTS  appbrandmessageSendCreateTimeIndex ON appbrandmessage ( status,isSend,createTime )", "CREATE INDEX IF NOT EXISTS  appbrandmessageTalkerTypeIndex ON appbrandmessage ( talker,type )"};

    public j(s53.e0 e0Var) {
        super(e0Var);
        g(d(), "appbrandmessage");
        a(new s53.c0(256, "appbrandmessage", s53.c0.a(3000001L, 3500000L, 102000001L, 105000000L, -1L, -1L)));
    }

    @Override // com.tencent.mm.storage.f
    public String f(String str) {
        nh5.a.g(null, str != null && str.length() > 0);
        if (d3.z3(str)) {
            return "appbrandmessage";
        }
        return null;
    }
}
