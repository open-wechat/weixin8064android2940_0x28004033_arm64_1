package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.jz;
import com.tencent.mm.plugin.finder.feed.model.FinderAudioCollectionLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class uk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTingAudioCollectionUI f104797d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderAudioCollectionLoader f104798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk(FinderTingAudioCollectionUI finderTingAudioCollectionUI, FinderAudioCollectionLoader finderAudioCollectionLoader) {
        super(0);
        this.f104797d = finderTingAudioCollectionUI;
        this.f104798e = finderAudioCollectionLoader;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView;
        FinderTingAudioCollectionUI finderTingAudioCollectionUI = this.f104797d;
        jz jzVar = finderTingAudioCollectionUI.f103828r;
        if (jzVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x = jzVar.f101166n.getF200111x();
        if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            textView.setText(R.string.f47781el3);
        }
        jz jzVar2 = finderTingAudioCollectionUI.f103828r;
        if (jzVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x2 = jzVar2.f101166n.getF200111x();
        TextView textView2 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        jz jzVar3 = finderTingAudioCollectionUI.f103828r;
        if (jzVar3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View f200111x3 = jzVar3.f101166n.getF200111x();
        View viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderTingAudioCollectionUI$initOnCreate$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderTingAudioCollectionUI$initOnCreate$1$1$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        FinderAudioCollectionLoader finderAudioCollectionLoader = finderTingAudioCollectionUI.f103829s;
        if (finderAudioCollectionLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        if (finderAudioCollectionLoader.getDataList().size() != finderTingAudioCollectionUI.f103832v) {
            String b16 = this.f104798e.getB();
            StringBuilder sb6 = new StringBuilder("fetchEndCallback: refresh count, old=");
            sb6.append(finderTingAudioCollectionUI.f103832v);
            sb6.append(", new=");
            FinderAudioCollectionLoader finderAudioCollectionLoader2 = finderTingAudioCollectionUI.f103829s;
            if (finderAudioCollectionLoader2 == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            sb6.append(finderAudioCollectionLoader2.getDataList().size());
            com.tencent.mm.sdk.platformtools.m2.j(b16, sb6.toString(), null);
            FinderAudioCollectionLoader finderAudioCollectionLoader3 = finderTingAudioCollectionUI.f103829s;
            if (finderAudioCollectionLoader3 == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            finderTingAudioCollectionUI.f103832v = finderAudioCollectionLoader3.getDataList().size();
            finderTingAudioCollectionUI.setMMTitle(finderTingAudioCollectionUI.getResources().getString(R.string.f0b, Integer.valueOf(finderTingAudioCollectionUI.f103832v)));
            Intent intent = new Intent();
            intent.putExtra("key_audio_collection_count", finderTingAudioCollectionUI.f103832v);
            finderTingAudioCollectionUI.setResult(-1, intent);
        }
        return oh5.f0.f319900a;
    }
}
