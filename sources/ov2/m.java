package ov2;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ui.circle.AtSomeoneView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class m extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public int f322654d;

    /* renamed from: e, reason: collision with root package name */
    public final List f322655e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final List f322656f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AtSomeoneView f322657g;

    public m(AtSomeoneView atSomeoneView) {
        this.f322657g = atSomeoneView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f322654d;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        l lVar = (l) h3Var;
        AtSomeoneView atSomeoneView = this.f322657g;
        boolean z16 = atSomeoneView.f131561i2 == i16;
        LinkedList linkedList = (LinkedList) this.f322655e;
        xt2.f fVar = (xt2.f) linkedList.get(i16);
        ImageView imageView = lVar.f322647e;
        imageView.setVisibility(8);
        if (fVar != null) {
            boolean zQ = a3.q();
            m mVar = lVar.f322651i;
            ImageView imageView2 = lVar.f322646d;
            if (zQ) {
                String str = fVar.f427621f;
                AtSomeoneView atSomeoneView2 = mVar.f322657g;
                if (((on0.f) atSomeoneView2.f131555c2).k(str)) {
                    Bitmap bitmap = (Bitmap) ((mn0.h) atSomeoneView2.f131555c2).get(str);
                    if (bitmap == null || bitmap.isRecycled()) {
                        aw2.v vVar = new aw2.v();
                        vVar.f10142a = false;
                        vVar.f10148g = 0.083333336f;
                        aw2.y.a().e(imageView2, str, vVar.a(), new k(mVar, str));
                    } else {
                        imageView2.setImageBitmap(bitmap);
                    }
                } else {
                    aw2.v vVar2 = new aw2.v();
                    vVar2.f10142a = false;
                    vVar2.f10148g = 0.083333336f;
                    aw2.y.a().e(imageView2, str, vVar2.a(), new k(mVar, str));
                }
            } else {
                wu0.f fVar2 = new wu0.f();
                fVar2.f417299t = true;
                vu0.a.b().h(fVar.f427621f, imageView2, fVar2.a());
            }
            lVar.f322648f.setText(fVar.f427620e);
            lVar.f322649g.setText(fVar.f427622g);
            if (mVar.f322657g.f131559g2.contains(fVar.f427619d)) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        if (oj.C()) {
            imageView.setImageResource(R.raw.game_at_select_someone_box_dark);
        } else {
            imageView.setImageResource(R.raw.game_at_select_someone_box);
        }
        if (z16) {
            View view = lVar.f322650h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$AtSomeoneAdapter$AtSomeoneViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/autogen/luggage/game/RemindUser;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$AtSomeoneAdapter$AtSomeoneViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/autogen/luggage/game/RemindUser;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = lVar.f322650h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$AtSomeoneAdapter$AtSomeoneViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/autogen/luggage/game/RemindUser;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView$AtSomeoneAdapter$AtSomeoneViewHolder", "onBindData", "(Lcom/tencent/mm/plugin/game/autogen/luggage/game/RemindUser;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        xt2.f fVar3 = (xt2.f) linkedList.get(i16);
        if (fVar3 != null) {
            ArrayList arrayList3 = (ArrayList) this.f322656f;
            if (arrayList3.contains(fVar3.f427619d)) {
                return;
            }
            HashMap map = new HashMap();
            map.put(Scopes.OPEN_ID, fVar3.f427619d);
            map.put("is_search", atSomeoneView.f131562j2 ? "1" : "0");
            com.tencent.mm.game.report.l.c(atSomeoneView.Z1, 101, 1, i16 + 1, 1, 0, com.tencent.mm.game.report.l.b(map));
            arrayList3.add(fVar3.f427619d);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new l(this, LayoutInflater.from(this.f322657g.Z1).inflate(R.layout.bdw, (ViewGroup) null));
    }
}
