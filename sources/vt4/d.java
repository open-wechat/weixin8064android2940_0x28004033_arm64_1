package vt4;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import cu1.h;
import dq.z0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import mh4.k1;
import org.json.JSONArray;
import org.json.JSONObject;
import qt1.s;
import rd5.t0;
import sb0.a3;
import tb0.a1;

/* loaded from: classes10.dex */
public final class d implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f386144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimilarEmojiQueryModel f386145e;

    public d(g gVar, SimilarEmojiQueryModel similarEmojiQueryModel) {
        this.f386144d = gVar;
        this.f386145e = similarEmojiQueryModel;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        boolean zOptBoolean;
        ((a3) ((a1) n0.c(a1.class))).getClass();
        if (!(n1Var instanceof k1) || i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.SimilarEmoji", "get response fail. errType:%d, errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            ArrayList arrayList = new ArrayList();
            a aVar = this.f386144d.f386151f;
            aVar.getClass();
            aVar.A(arrayList);
            if (this.f386145e.a()) {
                EmojiInfo emojiInfoN = ((h) ((gz.g) ((s) n0.c(s.class))).aa()).N(this.f386145e.f182667e);
                a aVar2 = this.f386144d.f386151f;
                o.d(emojiInfoN);
                aVar2.C(emojiInfoN);
            } else {
                a aVar3 = this.f386144d.f386151f;
                aVar3.getClass();
                aVar3.F(new EmojiInfo());
            }
            a aVar4 = this.f386144d.f386151f;
            aVar4.v(aVar4.getItemCount(), new z0(108));
            this.f386144d.f386151f.notifyDataSetChanged();
            return;
        }
        ((a3) ((a1) n0.c(a1.class))).getClass();
        String str2 = ((k1) n1Var).f305190o.f406011d;
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            zOptBoolean = jSONObject.optBoolean("continueFlag", false);
            try {
                arrayList2.addAll(g.b(this.f386144d, jSONArrayOptJSONArray));
                arrayList3.addAll(g.a(this.f386144d, jSONArrayOptJSONArray));
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            zOptBoolean = false;
        }
        a aVar5 = this.f386144d.f386151f;
        aVar5.getClass();
        aVar5.A(arrayList2);
        if (this.f386145e.a()) {
            EmojiInfo emojiInfoN2 = ((h) ((gz.g) ((s) n0.c(s.class))).aa()).N(this.f386145e.f182667e);
            a aVar6 = this.f386144d.f386151f;
            o.d(emojiInfoN2);
            aVar6.C(emojiInfoN2);
        } else {
            a aVar7 = this.f386144d.f386151f;
            aVar7.getClass();
            aVar7.F(new EmojiInfo());
        }
        this.f386144d.f386151f.f386133g = !arrayList2.isEmpty();
        if (arrayList2.isEmpty()) {
            a aVar8 = this.f386144d.f386151f;
            aVar8.v(aVar8.getItemCount(), new z0(106));
        }
        if (!zOptBoolean) {
            a aVar9 = this.f386144d.f386151f;
            new EmojiInfo();
            aVar9.getClass();
            aVar9.v(aVar9.getItemCount(), new z0(101));
        }
        this.f386144d.f386151f.notifyDataSetChanged();
        int size = arrayList3.size() < 8 ? arrayList3.size() : 8;
        List listSubList = arrayList3.subList(0, size);
        o.f(listSubList, "subList(...)");
        List listQ0 = ph5.n0.Q0(listSubList);
        arrayList3.clear();
        arrayList3.addAll(listQ0);
        ((t0) t0.f344539d).g(new ut4.b(size, arrayList3));
    }
}
