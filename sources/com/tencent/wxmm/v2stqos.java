package com.tencent.wxmm;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public class v2stqos {
    private static final String TAG = "WXMM.Voip[stqos]";
    public byte cFps;
    public byte cHPPMaxLyr;
    public byte cIPeriod;
    public byte cIReqFlag;
    public byte cQPmax;
    public byte cQPmin;
    public byte cRSLevel;
    public byte cResolution;
    public byte cRsvd1;
    public byte cRsvd2;
    public byte cSkipFlag;
    public byte cSwitch;
    public short iKbps;
    public byte[] s2p = new byte[14];

    public void parseS2PData() {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.s2p);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        this.iKbps = byteBufferWrap.getShort();
        this.cFps = byteBufferWrap.get();
        this.cIPeriod = byteBufferWrap.get();
        this.cRSLevel = byteBufferWrap.get();
        this.cQPmin = byteBufferWrap.get();
        this.cQPmax = byteBufferWrap.get();
        this.cHPPMaxLyr = byteBufferWrap.get();
        this.cSwitch = byteBufferWrap.get();
        this.cResolution = byteBufferWrap.get();
        this.cRsvd1 = byteBufferWrap.get();
        this.cRsvd2 = byteBufferWrap.get();
        this.cSkipFlag = byteBufferWrap.get();
        this.cIReqFlag = byteBufferWrap.get();
    }

    public void printS2P() {
    }
}
