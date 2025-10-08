package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ShareRoomHistoryStatStruct extends a {
    public long B;
    public long C;

    /* renamed from: e, reason: collision with root package name */
    public int f57440e;

    /* renamed from: f, reason: collision with root package name */
    public int f57441f;

    /* renamed from: g, reason: collision with root package name */
    public long f57442g;

    /* renamed from: m, reason: collision with root package name */
    public long f57448m;

    /* renamed from: n, reason: collision with root package name */
    public long f57449n;

    /* renamed from: o, reason: collision with root package name */
    public long f57450o;

    /* renamed from: u, reason: collision with root package name */
    public long f57456u;

    /* renamed from: v, reason: collision with root package name */
    public long f57457v;

    /* renamed from: w, reason: collision with root package name */
    public long f57458w;

    /* renamed from: d, reason: collision with root package name */
    public String f57439d = "";

    /* renamed from: h, reason: collision with root package name */
    public long f57443h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f57444i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f57445j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f57446k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f57447l = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f57451p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f57452q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f57453r = 0;

    /* renamed from: s, reason: collision with root package name */
    public long f57454s = 0;

    /* renamed from: t, reason: collision with root package name */
    public String f57455t = "";

    /* renamed from: x, reason: collision with root package name */
    public long f57459x = 0;

    /* renamed from: y, reason: collision with root package name */
    public long f57460y = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f57461z = 0;
    public long A = 0;

    @Override // ql3.a
    public int g() {
        return 20518;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57439d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57440e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57441f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57442g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57443h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57444i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57445j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57446k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57447l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57448m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57449n);
        stringBuffer.append(",");
        stringBuffer.append(this.f57450o);
        stringBuffer.append(",");
        stringBuffer.append(this.f57451p);
        stringBuffer.append(",");
        stringBuffer.append(this.f57452q);
        stringBuffer.append(",");
        stringBuffer.append(this.f57453r);
        stringBuffer.append(",");
        stringBuffer.append(this.f57454s);
        stringBuffer.append(",");
        stringBuffer.append(this.f57455t);
        stringBuffer.append(",");
        stringBuffer.append(this.f57456u);
        stringBuffer.append(",");
        stringBuffer.append(this.f57457v);
        stringBuffer.append(",");
        stringBuffer.append(this.f57458w);
        stringBuffer.append(",");
        stringBuffer.append(this.f57459x);
        stringBuffer.append(",");
        stringBuffer.append(this.f57460y);
        stringBuffer.append(",");
        stringBuffer.append(this.f57461z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        stringBuffer.append(",");
        stringBuffer.append(this.C);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RoomId:");
        stringBuffer.append(this.f57439d);
        stringBuffer.append("\r\nIsSharable:");
        stringBuffer.append(this.f57440e);
        stringBuffer.append("\r\nHasClickedShareEntrance:");
        stringBuffer.append(this.f57441f);
        stringBuffer.append("\r\nInvitedCount:");
        stringBuffer.append(this.f57442g);
        stringBuffer.append("\r\nDefaultShareCount:");
        stringBuffer.append(this.f57443h);
        stringBuffer.append("\r\nFinalShareCount:");
        stringBuffer.append(this.f57444i);
        stringBuffer.append("\r\nFinalShareCountByType:");
        stringBuffer.append(this.f57445j);
        stringBuffer.append("\r\nFinalShareSize:");
        stringBuffer.append(this.f57446k);
        stringBuffer.append("\r\nExceedCountPopupCount:");
        stringBuffer.append(this.f57447l);
        stringBuffer.append("\r\nExceedSizePopupCount:");
        stringBuffer.append(this.f57448m);
        stringBuffer.append("\r\nClickClearCount:");
        stringBuffer.append(this.f57449n);
        stringBuffer.append("\r\nSlideSelectCount:");
        stringBuffer.append(this.f57450o);
        stringBuffer.append("\r\nSlideUnSelectCount:");
        stringBuffer.append(this.f57451p);
        stringBuffer.append("\r\nClickSelectCount:");
        stringBuffer.append(this.f57452q);
        stringBuffer.append("\r\nClickUnSelectCount:");
        stringBuffer.append(this.f57453r);
        stringBuffer.append("\r\nUploadTimeCost:");
        stringBuffer.append(this.f57454s);
        stringBuffer.append("\r\nInvitedUsrs:");
        stringBuffer.append(this.f57455t);
        stringBuffer.append("\r\nFinalStatus:");
        stringBuffer.append(this.f57456u);
        stringBuffer.append("\r\nManualReTryTime:");
        stringBuffer.append(this.f57457v);
        stringBuffer.append("\r\nFinalShareTextSize:");
        stringBuffer.append(this.f57458w);
        stringBuffer.append("\r\nReSelectUpSize:");
        stringBuffer.append(this.f57459x);
        stringBuffer.append("\r\nReSelectUpCount:");
        stringBuffer.append(this.f57460y);
        stringBuffer.append("\r\nIsAssociate:");
        stringBuffer.append(this.f57461z);
        stringBuffer.append("\r\nUploadFailedCount:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nUploadWaitPopupCount:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\nUploadFailPopupCount:");
        stringBuffer.append(this.C);
        return stringBuffer.toString();
    }
}
