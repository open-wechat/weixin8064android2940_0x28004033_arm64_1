package com.tencent.mars.mm;

import java.io.Serializable;

/* loaded from: classes9.dex */
public class ConnectRecord implements Serializable {
    public int bizType = 0;
    public int protoType = 0;
    public boolean connectSucceed = false;
    public long beginTimestampMs = 0;
    public int costMs = 0;
    public int netType = 0;

    public static class BizType {
        public static final int CDN = 1;
        public static final int CGI = 0;
    }

    public static class ProtoType {
        public static final int QUIC = 1;
        public static final int TCP = 0;
    }
}
