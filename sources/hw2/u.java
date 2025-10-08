package hw2;

import android.content.ContentValues;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import cw2.m0;
import gl.d4;
import ht4.i0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class u implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f265436a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dw2.x f265437b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f265438c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f265439d;

    public u(List list, dw2.x xVar, HashMap map, x xVar2) {
        this.f265436a = list;
        this.f265437b = xVar;
        this.f265438c = map;
        this.f265439d = xVar2;
    }

    @Override // a65.a
    public Object call(Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        LinkedList linkedList;
        int iE;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        HashMap map = this.f265438c;
        if (i16 == 0 && fVar.f66521b == 0 && (linkedList = ((ew2.k) fVar.f66523d).f224384d) != null) {
            m2.j("GameLife.ContactService", "get contact from server success, count %d", Integer.valueOf(linkedList.size()));
            LinkedList<ew2.b> chat_user_info_list = ((ew2.k) fVar.f66523d).f224384d;
            kotlin.jvm.internal.o.f(chat_user_info_list, "chat_user_info_list");
            ArrayList arrayList = new ArrayList(ph5.d0.q(chat_user_info_list, 10));
            for (ew2.b bVar : chat_user_info_list) {
                kotlin.jvm.internal.o.d(bVar);
                m mVar = new m();
                mVar.field_username = bVar.f224362d;
                mVar.field_nickname = bVar.f224363e;
                mVar.field_avatarURL = bVar.f224364f;
                mVar.field_sex = bVar.f224365g;
                mVar.field_tag = bVar.f224366h;
                mVar.field_jumpInfo = bVar.f224367i;
                mVar.field_accountType = bVar.f224368m;
                arrayList.add(mVar);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m mVar2 = (m) it.next();
                mVar2.D0();
                x xVar = this.f265439d;
                xVar.getClass();
                String strY0 = mVar2.y0();
                xVar.f265443d.put(strY0, mVar2);
                ((u1) ((i3) j1.s(i3.class))).fa().k0(strY0);
                a0 a0VarSa = ((m0) n0.c(m0.class)).sa();
                mVar2.field_updateTime = kc.c();
                String field_username = mVar2.field_username;
                kotlin.jvm.internal.o.f(field_username, "field_username");
                m mVarX0 = a0VarSa.x0(field_username);
                i0 i0Var = a0VarSa.f265401d;
                if (mVarX0 == null) {
                    iE = (int) i0Var.c("GameLifeContact", d4.COL_USERNAME, mVar2.convertTo());
                    m2.j("GameLife.ContactStorage", "insertContact[" + iE + "] " + mVar2.D0(), null);
                } else {
                    ContentValues contentValuesConvertTo = mVar2.convertTo();
                    contentValuesConvertTo.remove("rowid");
                    iE = i0Var.e("GameLifeContact", contentValuesConvertTo, "username=?", new String[]{mVar2.field_username});
                    m2.j("GameLife.ContactStorage", "updateContact[" + iE + "] " + mVar2.D0(), null);
                }
                if (iE > 0) {
                    a0VarSa.doNotify("GameLifeContact", 3, mVar2.y0());
                }
                map.put(mVar2.y0(), mVar2);
            }
        } else {
            m2.e("GameLife.ContactService", "get contact from server failed " + fVar.f66520a + ' ' + fVar.f66521b + ' ' + fVar.f66522c, null);
        }
        for (String str : this.f265436a) {
            if (!map.containsKey(str)) {
                m mVar3 = new m();
                mVar3.field_username = str;
                mVar3.B = false;
                map.put(str, mVar3);
            }
        }
        kotlin.jvm.internal.o.e(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.tencent.mm.plugin.gamelife.api.IGameLifeContact>");
        this.f265437b.a(map);
        return oh5.f0.f319900a;
    }
}
