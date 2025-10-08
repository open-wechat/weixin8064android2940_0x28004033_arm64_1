package com.tencent.mm.chatroom.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.LinkedList;
import java.util.List;
import rt.z;

/* loaded from: classes.dex */
public class RoomManagerPreference extends Preference {
    public final List K;

    public RoomManagerPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = new LinkedList();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        ((TextView) view.findViewById(R.id.obc)).setText(this.f186184h);
        ImageView imageView = (ImageView) view.findViewById(R.id.h5o);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.h5p);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.h5q);
        imageView.setVisibility(4);
        imageView2.setVisibility(4);
        imageView3.setVisibility(4);
        int i16 = 0;
        while (true) {
            List list = this.K;
            if (i16 >= ((LinkedList) list).size()) {
                return;
            }
            if (i16 == 0) {
                ((w) ((z) n0.c(z.class))).ma(imageView, ((d3) ((LinkedList) list).get(0)).h1(), 0.15f);
                imageView.setVisibility(0);
            } else if (1 == i16) {
                ((w) ((z) n0.c(z.class))).ma(imageView2, ((d3) ((LinkedList) list).get(1)).h1(), 0.15f);
                imageView2.setVisibility(0);
            } else if (2 == i16) {
                imageView3.setVisibility(0);
                ((w) ((z) n0.c(z.class))).ma(imageView3, ((d3) ((LinkedList) list).get(2)).h1(), 0.15f);
            }
            i16++;
        }
    }

    public RoomManagerPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = new LinkedList();
    }
}
