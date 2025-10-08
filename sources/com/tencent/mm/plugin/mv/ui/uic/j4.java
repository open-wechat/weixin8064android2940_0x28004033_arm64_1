package com.tencent.mm.plugin.mv.ui.uic;

import android.app.ProgressDialog;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.model.flex.MusicMvFlexLiveList;
import com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.kg4;
import wq4.lh4;
import wq4.mo3;

/* loaded from: classes9.dex */
public final class j4 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f142403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c3 f142404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f142405f;

    public j4(v4 v4Var, c3 c3Var, HashMap map) {
        this.f142403d = v4Var;
        this.f142404e = c3Var;
        this.f142405f = map;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        mo3 mo3Var;
        zt0.a aVar = (zt0.a) obj;
        int i16 = i4.f142387a[aVar.f9202a.ordinal()];
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 1) {
            v4 v4Var = this.f142403d;
            ProgressDialog progressDialog = v4Var.f142682q;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            int i17 = aVar.f9204c;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFlexEditUIC", "errType:" + aVar.f9203b + ", errCode:" + i17, null);
            } else {
                Object value = this.f142404e.f142262g.getValue();
                if (value != null && (mo3Var = aVar.f9207f) != null) {
                    LinkedList list = ((kg4) mo3Var).getList(1);
                    kotlin.jvm.internal.o.f(list, "getRes_list(...)");
                    lh4 lh4VarB3 = v4.B3(v4Var, (lh4) value, list, this.f142405f);
                    lh4VarB3.set(2, "");
                    Intent intent = new Intent(v4Var.getActivity(), (Class<?>) MusicMvFreeMakerPreviewUI.class);
                    intent.putExtra("key_track_data", lh4VarB3.toByteArray());
                    intent.putExtra("key_seek_to_start", true);
                    ah0.v.g(intent, v4Var.getActivity().getIntent(), "key_mv_from_scene", 0);
                    AppCompatActivity activity = v4Var.getActivity();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerFlexEditUIC", "handleArrangementResp", "(Lcom/tencent/mm/protocal/protobuf/MusicMvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    activity.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(activity, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerFlexEditUIC", "handleArrangementResp", "(Lcom/tencent/mm/protocal/protobuf/MusicMvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    MusicMvFlexLiveList musicMvFlexLiveList = v4Var.f142676h;
                    ArrayList arrayList2 = musicMvFlexLiveList.f143239o;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((ya3.c) next).f433461m > 0) {
                            arrayList3.add(next);
                        }
                    }
                    int size = arrayList3.size();
                    xa3.g0.f421913a.a((musicMvFlexLiveList.f143239o.size() - size) - 1, size);
                }
            }
        }
        return f0Var;
    }
}
