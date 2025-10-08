package com.tencent.mm.ui.anim;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import fw4.f;
import fw4.l;
import fw4.m;
import fw4.p;
import fw4.q;
import fw4.r;
import fw4.s;
import fw4.t;
import hi5.d;
import hi5.e;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import ph5.c0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/anim/RepairerSharedElementDemo2;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class RepairerSharedElementDemo2 extends MMSecDataActivity {

    /* renamed from: n */
    public static List f185559n;

    /* renamed from: e */
    public final List f185560e = c0.i(Integer.valueOf(R.raw.text_state_default_image_1_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_2_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_3_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_4_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_5_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_6_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_7_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_8_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_9_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_10_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_11_filled_colorful), Integer.valueOf(R.raw.text_state_default_image_12_filled_colorful));

    /* renamed from: f */
    public final g f185561f = h.a(new t(this));

    /* renamed from: g */
    public final g f185562g = h.a(new s(this));

    /* renamed from: h */
    public final g f185563h = h.a(new m(this));

    /* renamed from: i */
    public final g f185564i = h.a(new l(this));

    /* renamed from: m */
    public final LinkedList f185565m = new LinkedList();

    public final List L6(int i16) {
        LinkedList linkedList = new LinkedList();
        for (int i17 = 0; i17 < i16; i17++) {
            d dVar = e.f262034d;
            List list = this.f185560e;
            linkedList.add(list.get(dVar.d(list.size())));
        }
        return linkedList;
    }

    public final RecyclerView M6() {
        Object value = ((n) this.f185561f).getValue();
        o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public void N6(List dataList) throws Resources.NotFoundException {
        o.g(dataList, "dataList");
        int i16 = dataList.size() > 1 ? dataList.size() <= 4 ? 2 : 3 : 1;
        LinkedList linkedList = this.f185565m;
        linkedList.clear();
        M6().setLayoutManager(new GridLayoutManager(this, i16));
        M6().setAdapter(new f(dataList, 9, linkedList));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bh);
        if (M6().getItemDecorationCount() > 0) {
            M6().S0(0);
        }
        M6().N(new r(dimensionPixelSize));
    }

    public void O6(int i16) throws Resources.NotFoundException {
        List listL6 = L6(i16);
        N6(listL6);
        ((EditText) ((n) this.f185563h).getValue()).setText(String.valueOf(i16));
        f185559n = listL6;
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void finishAfterTransition() {
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bpe;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        g gVar = this.f185562g;
        Object value = ((n) gVar).getValue();
        o.f(value, "getValue(...)");
        ((RecyclerView) value).setLayoutManager(new GridLayoutManager(this, 8));
        LinkedList linkedList = new LinkedList();
        for (int i16 = 1; i16 < 30; i16++) {
            linkedList.add(Integer.valueOf(i16));
        }
        Object value2 = ((n) gVar).getValue();
        o.f(value2, "getValue(...)");
        ((RecyclerView) value2).setAdapter(new fw4.g(linkedList, new q(this)));
        ((Button) ((n) this.f185564i).getValue()).setOnClickListener(new fw4.n(this));
        O6(9);
        M6().setOnTouchListener(fw4.o.f233958d);
        M6().setOnClickListener(new p(this));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        initView();
    }
}
