package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class GameLibraryCategoriesView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f132463d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f132464e;

    /* renamed from: f, reason: collision with root package name */
    public int f132465f;

    /* renamed from: g, reason: collision with root package name */
    public int f132466g;

    /* renamed from: h, reason: collision with root package name */
    public int f132467h;

    public GameLibraryCategoriesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132463d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameLibraryCategoriesView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!(view.getTag() instanceof c4)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameLibraryCategoriesView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        c4 c4Var = (c4) view.getTag();
        boolean zK0 = x8.K0(c4Var.f132642d);
        Context context = this.f132463d;
        if (zK0) {
            Intent intent = new Intent(context, (Class<?>) GameCategoryUI.class);
            intent.putExtra("extra_type", 1);
            intent.putExtra("extra_category_id", c4Var.f132639a);
            intent.putExtra("extra_category_name", c4Var.f132641c);
            intent.putExtra("game_report_from_scene", c4Var.f132639a + 100);
            Context context2 = this.f132463d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameLibraryCategoriesView", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/game/ui/GameLibraryCategoriesView", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            i16 = 6;
        } else {
            aw2.f.u(context, c4Var.f132642d);
            i16 = 7;
        }
        com.tencent.mm.game.report.l.c(this.f132463d, 11, c4Var.f132639a + 100, c4Var.f132643e, i16, this.f132465f, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameLibraryCategoriesView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132464e = (LinearLayout) findViewById(R.id.gms);
        Context context = this.f132463d;
        int width = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
        int i16 = (width * 100) / 750;
        this.f132466g = i16;
        int i17 = (width - (i16 * 6)) / 14;
        this.f132467h = i17;
        this.f132464e.setPadding(i17, is4.a.b(context, 12), this.f132467h, is4.a.b(context, 12));
    }

    public void setData(LinkedList<c4> linkedList) {
        if (linkedList == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameLibraryCategoriesView", "No categories", null);
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f132464e.removeAllViews();
        Iterator<c4> it = linkedList.iterator();
        while (it.hasNext()) {
            c4 next = it.next();
            Context context = this.f132463d;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            ImageView imageView = new ImageView(context);
            ImageView.ScaleType scaleType = ImageView.ScaleType.MATRIX;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            vu0.a aVarB = vu0.a.b();
            String str = next.f132640b;
            wu0.f fVar = new wu0.f();
            fVar.f417282c = true;
            aVarB.h(str, imageView, fVar.a());
            int i16 = this.f132466g;
            linearLayout.addView(imageView, i16, i16);
            TextView textView = new TextView(context);
            textView.setText(next.f132641c);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(getResources().getColor(R.color.f36062tk));
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setGravity(17);
            textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            textView.setPadding(0, is4.a.b(context, 6), 0, 0);
            linearLayout.addView(textView);
            linearLayout.setTag(next);
            linearLayout.setOnClickListener(this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            int i17 = this.f132467h;
            layoutParams.setMargins(i17, 0, i17, 0);
            this.f132464e.addView(linearLayout, layoutParams);
        }
    }

    public void setSourceScene(int i16) {
        this.f132465f = i16;
    }
}
