package com.tencent.tav.player;

/* loaded from: classes13.dex */
public class PlayerMessage {
    public Object bizMsg1;
    public Callback callback;
    public String form;
    public long msgId;

    public PlayerMessage(Object obj, long j16) {
        this.bizMsg1 = obj;
        this.msgId = j16;
    }

    public String toString() {
        return "PlayerMessage{bizMsg1=" + this.bizMsg1 + ", form='" + this.form + "', msgId=" + this.msgId + '}';
    }

    public PlayerMessage(Object obj, String str, long j16) {
        this.bizMsg1 = obj;
        this.form = str;
        this.msgId = j16;
    }

    public PlayerMessage(Object obj, String str, long j16, Callback callback) {
        this.bizMsg1 = obj;
        this.form = str;
        this.msgId = j16;
        this.callback = callback;
    }
}
