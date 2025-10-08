package ot1;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;

/* loaded from: classes10.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f322257a;

    /* renamed from: b, reason: collision with root package name */
    public String f322258b;

    /* renamed from: c, reason: collision with root package name */
    public final View f322259c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f322260d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f322261e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f322262f;

    public d(Context context, int i16) {
        this.f322257a = context;
        this.f322259c = ad.b(context).inflate(i16, (ViewGroup) null);
        a();
    }

    public final void a() {
        View view = this.f322259c;
        if (view == null) {
            m2.s("MicroMsg.emoji.BaseEmojiStoreItemViewHolder", "initView failed. root is null.", null);
            return;
        }
        this.f322260d = (ImageView) view.findViewById(R.id.hhr);
        this.f322261e = (TextView) view.findViewById(R.id.hjn);
        this.f322262f = (ImageView) view.findViewById(R.id.hhm);
    }

    public d(Context context, View view) {
        this.f322257a = context;
        this.f322259c = view;
        a();
    }
}
