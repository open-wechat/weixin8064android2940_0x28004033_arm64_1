package ck1;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import org.json.JSONObject;
import wq4.bo;
import wq4.j70;
import wq4.oh5;
import wq4.sk5;
import wq4.tn;
import wq4.vn;

/* loaded from: classes12.dex */
public class c extends dk1.a {

    /* renamed from: o */
    public static b f24435o;

    /* renamed from: h */
    public CharSequence f24436h;

    /* renamed from: i */
    public CharSequence f24437i;

    /* renamed from: j */
    public CharSequence f24438j;

    /* renamed from: k */
    public CharSequence f24439k;

    /* renamed from: l */
    public String f24440l;

    /* renamed from: m */
    public boolean f24441m;

    /* renamed from: n */
    public boolean f24442n;

    public c(Object obj) {
        super(5, obj);
    }

    @Override // vw4.c
    public void a(Context context, vw4.a aVar, Object... objArr) {
        Object obj;
        sk5 sk5Var;
        vj.o oVar;
        CharSequence charSequence;
        if (this.f387033c) {
            return;
        }
        vj.j jVarJ = null;
        if (context == null || aVar == null || (obj = this.f387032b) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDataItem", "Context or ViewHolder or DataItem or DataItem.data is null.", null);
            return;
        }
        if (!(aVar instanceof a)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDataItem", "The DataItem is not a instance of BizContactViewHolder.", null);
            return;
        }
        if (!(obj instanceof bo)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDataItem", "The ViewHolder is not a instance of BusinessResultItem.", null);
            return;
        }
        a aVar2 = (a) aVar;
        tn tnVar = ((bo) obj).f395764e;
        if (tnVar == null || (sk5Var = tnVar.f410881f) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDataItem", "The brItem.ContactItem or brItem.ContactItem.ContactItem is null.", null);
            return;
        }
        vn vnVar = tnVar.f410880e;
        if (objArr != null && objArr.length > 1) {
            Object obj2 = objArr[1];
            if (obj2 instanceof List) {
                this.f212073d = (List) obj2;
            }
        }
        this.f24440l = sk5Var.f409953d.f406577d;
        this.f24438j = vnVar == null ? "" : vnVar.f412667e;
        oh5 oh5Var = sk5Var.f409954e;
        try {
            this.f24437i = bk1.j.c(context, oh5Var == null ? null : oh5Var.f406577d, this.f212073d, (int) aVar2.f24424b.getTextSize());
        } catch (Exception unused) {
            this.f24437i = "";
        }
        String str = sk5Var.f409953d.f406577d;
        j70 j70Var = sk5Var.f409967u;
        if (j70Var != null) {
            oVar = new vj.o();
            oVar.field_username = str;
            int i16 = bk1.j.f16623a;
            oVar.field_brandFlag = j70Var.f402141d;
            oVar.field_brandIconURL = j70Var.f402144g;
            oVar.field_brandInfo = j70Var.f402143f;
            oVar.field_extInfo = j70Var.f402142e;
        } else {
            oVar = null;
        }
        if (oVar != null && oVar.K0(false) != null) {
            jVarJ = oVar.K0(false).j();
        }
        if (jVarJ != null) {
            vj.n nVarK0 = oVar.K0(false);
            JSONObject jSONObject = nVarK0.f383188a;
            if (jSONObject != null) {
                nVarK0.f383210w = x8.O(jSONObject.optString("IsTrademarkProtection"), 0) == 1;
            }
            this.f24442n = nVarK0.f383210w && !x8.K0(jVarJ.f383110b);
            this.f24441m = sk5Var.f409960n != 0;
        }
        String str2 = sk5Var.f409963q;
        if (this.f212073d.size() > 0 && str2 != null && str2.toLowerCase().equals(((String) this.f212073d.get(0)).toLowerCase())) {
            try {
                this.f24439k = bk1.j.c(context, str2, this.f212073d, (int) aVar2.f24428f.getTextSize());
                this.f24439k = TextUtils.concat(context.getResources().getString(R.string.id5), this.f24439k);
            } catch (Exception unused2) {
                this.f24439k = "";
            }
        }
        CharSequence charSequence2 = this.f24439k;
        if (charSequence2 == null || charSequence2.length() == 0 || (charSequence = this.f24438j) == null || ((String) charSequence).length() == 0) {
            try {
                this.f24436h = bk1.j.c(context, sk5Var.f409958i, this.f212073d, (int) aVar2.f24426d.getTextSize());
            } catch (Exception unused3) {
                this.f24436h = "";
            }
        }
        this.f387033c = true;
    }

    @Override // vw4.c
    public vw4.a b() {
        return new a();
    }

    @Override // vw4.c
    public vw4.b c() {
        if (f24435o == null) {
            f24435o = new b();
        }
        return f24435o;
    }
}
