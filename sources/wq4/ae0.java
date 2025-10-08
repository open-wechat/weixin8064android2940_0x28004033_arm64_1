package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ae0 extends yf5 {

    /* renamed from: d */
    public yd0 f394685d;

    /* renamed from: e */
    public qd0 f394686e;

    /* renamed from: f */
    public rd0 f394687f;

    /* renamed from: g */
    public kd0 f394688g;

    /* renamed from: h */
    public vd0 f394689h;

    /* renamed from: i */
    public nd0 f394690i;

    /* renamed from: m */
    public sd0 f394691m;

    /* renamed from: n */
    public ud0 f394692n;

    /* renamed from: o */
    public od0 f394693o;

    /* renamed from: p */
    public wd0 f394694p;

    /* renamed from: q */
    public be0 f394695q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ae0)) {
            return false;
        }
        ae0 ae0Var = (ae0) fVar;
        return oy0.f.a(this.BaseResponse, ae0Var.BaseResponse) && oy0.f.a(this.f394685d, ae0Var.f394685d) && oy0.f.a(this.f394686e, ae0Var.f394686e) && oy0.f.a(this.f394687f, ae0Var.f394687f) && oy0.f.a(this.f394688g, ae0Var.f394688g) && oy0.f.a(this.f394689h, ae0Var.f394689h) && oy0.f.a(this.f394690i, ae0Var.f394690i) && oy0.f.a(this.f394691m, ae0Var.f394691m) && oy0.f.a(this.f394692n, ae0Var.f394692n) && oy0.f.a(this.f394693o, ae0Var.f394693o) && oy0.f.a(this.f394694p, ae0Var.f394694p) && oy0.f.a(this.f394695q, ae0Var.f394695q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            yd0 yd0Var = this.f394685d;
            if (yd0Var != null) {
                aVar.i(2, yd0Var.computeSize());
                this.f394685d.writeFields(aVar);
            }
            qd0 qd0Var = this.f394686e;
            if (qd0Var != null) {
                aVar.i(3, qd0Var.computeSize());
                this.f394686e.writeFields(aVar);
            }
            rd0 rd0Var = this.f394687f;
            if (rd0Var != null) {
                aVar.i(4, rd0Var.computeSize());
                this.f394687f.writeFields(aVar);
            }
            kd0 kd0Var = this.f394688g;
            if (kd0Var != null) {
                aVar.i(5, kd0Var.computeSize());
                this.f394688g.writeFields(aVar);
            }
            vd0 vd0Var = this.f394689h;
            if (vd0Var != null) {
                aVar.i(6, vd0Var.computeSize());
                this.f394689h.writeFields(aVar);
            }
            nd0 nd0Var = this.f394690i;
            if (nd0Var != null) {
                aVar.i(7, nd0Var.computeSize());
                this.f394690i.writeFields(aVar);
            }
            sd0 sd0Var = this.f394691m;
            if (sd0Var != null) {
                aVar.i(8, sd0Var.computeSize());
                this.f394691m.writeFields(aVar);
            }
            ud0 ud0Var = this.f394692n;
            if (ud0Var != null) {
                aVar.i(9, ud0Var.computeSize());
                this.f394692n.writeFields(aVar);
            }
            od0 od0Var = this.f394693o;
            if (od0Var != null) {
                aVar.i(10, od0Var.computeSize());
                this.f394693o.writeFields(aVar);
            }
            wd0 wd0Var = this.f394694p;
            if (wd0Var != null) {
                aVar.i(11, wd0Var.computeSize());
                this.f394694p.writeFields(aVar);
            }
            be0 be0Var = this.f394695q;
            if (be0Var != null) {
                aVar.i(12, be0Var.computeSize());
                this.f394695q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            yd0 yd0Var2 = this.f394685d;
            if (yd0Var2 != null) {
                i17 += gl5.a.i(2, yd0Var2.computeSize());
            }
            qd0 qd0Var2 = this.f394686e;
            if (qd0Var2 != null) {
                i17 += gl5.a.i(3, qd0Var2.computeSize());
            }
            rd0 rd0Var2 = this.f394687f;
            if (rd0Var2 != null) {
                i17 += gl5.a.i(4, rd0Var2.computeSize());
            }
            kd0 kd0Var2 = this.f394688g;
            if (kd0Var2 != null) {
                i17 += gl5.a.i(5, kd0Var2.computeSize());
            }
            vd0 vd0Var2 = this.f394689h;
            if (vd0Var2 != null) {
                i17 += gl5.a.i(6, vd0Var2.computeSize());
            }
            nd0 nd0Var2 = this.f394690i;
            if (nd0Var2 != null) {
                i17 += gl5.a.i(7, nd0Var2.computeSize());
            }
            sd0 sd0Var2 = this.f394691m;
            if (sd0Var2 != null) {
                i17 += gl5.a.i(8, sd0Var2.computeSize());
            }
            ud0 ud0Var2 = this.f394692n;
            if (ud0Var2 != null) {
                i17 += gl5.a.i(9, ud0Var2.computeSize());
            }
            od0 od0Var2 = this.f394693o;
            if (od0Var2 != null) {
                i17 += gl5.a.i(10, od0Var2.computeSize());
            }
            wd0 wd0Var2 = this.f394694p;
            if (wd0Var2 != null) {
                i17 += gl5.a.i(11, wd0Var2.computeSize());
            }
            be0 be0Var2 = this.f394695q;
            return be0Var2 != null ? i17 + gl5.a.i(12, be0Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        ae0 ae0Var = (ae0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    ae0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    yd0 yd0Var3 = new yd0();
                    if (bArr2 != null && bArr2.length > 0) {
                        yd0Var3.parseFrom(bArr2);
                    }
                    ae0Var.f394685d = yd0Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    qd0 qd0Var3 = new qd0();
                    if (bArr3 != null && bArr3.length > 0) {
                        qd0Var3.parseFrom(bArr3);
                    }
                    ae0Var.f394686e = qd0Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    rd0 rd0Var3 = new rd0();
                    if (bArr4 != null && bArr4.length > 0) {
                        rd0Var3.parseFrom(bArr4);
                    }
                    ae0Var.f394687f = rd0Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    kd0 kd0Var3 = new kd0();
                    if (bArr5 != null && bArr5.length > 0) {
                        kd0Var3.parseFrom(bArr5);
                    }
                    ae0Var.f394688g = kd0Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    vd0 vd0Var3 = new vd0();
                    if (bArr6 != null && bArr6.length > 0) {
                        vd0Var3.parseFrom(bArr6);
                    }
                    ae0Var.f394689h = vd0Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    nd0 nd0Var3 = new nd0();
                    if (bArr7 != null && bArr7.length > 0) {
                        nd0Var3.parseFrom(bArr7);
                    }
                    ae0Var.f394690i = nd0Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    sd0 sd0Var3 = new sd0();
                    if (bArr8 != null && bArr8.length > 0) {
                        sd0Var3.parseFrom(bArr8);
                    }
                    ae0Var.f394691m = sd0Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    ud0 ud0Var3 = new ud0();
                    if (bArr9 != null && bArr9.length > 0) {
                        ud0Var3.parseFrom(bArr9);
                    }
                    ae0Var.f394692n = ud0Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    od0 od0Var3 = new od0();
                    if (bArr10 != null && bArr10.length > 0) {
                        od0Var3.parseFrom(bArr10);
                    }
                    ae0Var.f394693o = od0Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    wd0 wd0Var3 = new wd0();
                    if (bArr11 != null && bArr11.length > 0) {
                        wd0Var3.parseFrom(bArr11);
                    }
                    ae0Var.f394694p = wd0Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    be0 be0Var3 = new be0();
                    if (bArr12 != null && bArr12.length > 0) {
                        be0Var3.parseFrom(bArr12);
                    }
                    ae0Var.f394695q = be0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            kd kdVar = this.BaseResponse;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "BaseResponse", kdVar, false);
            eVar.d(jSONObject, "strategy_control_info", this.f394685d, false);
            eVar.d(jSONObject, "msg_resort_control_info", this.f394686e, false);
            eVar.d(jSONObject, "msg_resort_user_config", this.f394687f, false);
            eVar.d(jSONObject, "appmsg_cover_preload_strategy", this.f394688g, false);
            eVar.d(jSONObject, "rec_feeds_strategy", this.f394689h, false);
            eVar.d(jSONObject, "box_search_strategy", this.f394690i, false);
            eVar.d(jSONObject, "notify_strategy", this.f394691m, false);
            eVar.d(jSONObject, "product_evaluation_card_strategy", this.f394692n, false);
            eVar.d(jSONObject, "follow_bar_strategy", this.f394693o, false);
            eVar.d(jSONObject, "remain_acticle_strategy", this.f394694p, false);
            eVar.d(jSONObject, "timeline_ui_strategy", this.f394695q, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
