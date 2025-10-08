package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class tg0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108419d;

    public tg0(ViewGroup viewGroup) {
        this.f108419d = viewGroup;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Resources.NotFoundException {
        if (kotlin.jvm.internal.o.b((Boolean) obj, Boolean.TRUE)) {
            ViewGroup viewGroup = this.f108419d;
            Context context = viewGroup.getContext();
            String string = viewGroup.getContext().getResources().getString(R.string.efb);
            Boolean bool = tw4.u7.f367813h;
            Toast toastMakeText = Toast.makeText(context, "", 0);
            View viewInflate = View.inflate(context, R.layout.f44481rq, null);
            ((WeImageView) viewInflate.findViewById(R.id.f43532oe2)).setImageResource(R.raw.icon_song_filled);
            TextView textView = (TextView) viewInflate.findViewById(R.id.f43533oe3);
            textView.setText(string);
            textView.getViewTreeObserver().addOnGlobalLayoutListener(new tw4.o7(textView, context));
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.setView(viewInflate);
            toastMakeText.show();
        }
    }
}
