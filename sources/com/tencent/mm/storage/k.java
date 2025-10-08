package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class k extends f {

    /* renamed from: c */
    public static final String[] f183534c = {"CREATE TABLE IF NOT EXISTS appbrandnotifymessage ( msgId INTEGER PRIMARY KEY, msgSvrId INTEGER , type INT, status INT, isSend INT, isShowTimer INTEGER, createTime INTEGER, talker TEXT, content TEXT, imgPath TEXT, reserved TEXT, lvbuffer BLOB, transContent TEXT, transBrandWording TEXT ) ", "CREATE INDEX IF NOT EXISTS  appbrandnotifymessageSvrIdIndex ON appbrandnotifymessage ( msgSvrId )", "CREATE INDEX IF NOT EXISTS  appbrandnotifymessageTalkerIndex ON appbrandnotifymessage ( talker )", "CREATE INDEX IF NOT EXISTS  appbrandnotifymessageTalerStatusIndex ON appbrandnotifymessage ( talker,status )", "CREATE INDEX IF NOT EXISTS  appbrandnotifymessageCreateTimeIndex ON appbrandnotifymessage ( createTime )", "CREATE INDEX IF NOT EXISTS  appbrandnotifymessageCreateTaklerTimeIndex ON appbrandnotifymessage ( talker,createTime )", "CREATE INDEX IF NOT EXISTS  appbrandnotifymessageSendCreateTimeIndex ON appbrandnotifymessage ( status,isSend,createTime )", "CREATE INDEX IF NOT EXISTS  appbrandnotifymessageTalkerTypeIndex ON appbrandnotifymessage ( talker,type )"};

    public k(s53.e0 e0Var) {
        super(e0Var);
        g(d(), "appbrandnotifymessage");
        a(new s53.c0(32, "appbrandnotifymessage", s53.c0.a(3500001L, 4000000L, 105000001L, 108000000L, -1L, -1L)));
    }

    @Override // com.tencent.mm.storage.f
    public String f(String str) {
        nh5.a.g(null, str != null && str.length() > 0);
        if (d3.A3(str)) {
            return "appbrandnotifymessage";
        }
        return null;
    }
}
