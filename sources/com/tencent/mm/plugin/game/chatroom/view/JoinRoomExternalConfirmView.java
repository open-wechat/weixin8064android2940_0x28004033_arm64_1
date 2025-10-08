package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/game/chatroom/view/JoinRoomExternalConfirmView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "game-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class JoinRoomExternalConfirmView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public long f130594d;

    /* renamed from: e, reason: collision with root package name */
    public long f130595e;

    /* renamed from: f, reason: collision with root package name */
    public final gu2.g f130596f;

    public JoinRoomExternalConfirmView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bml, (ViewGroup) this, false);
        addView(viewInflate);
        int i17 = R.id.c9y;
        FixAspectRatioAndTopCropImageView fixAspectRatioAndTopCropImageView = (FixAspectRatioAndTopCropImageView) q5.b.a(viewInflate, R.id.c9y);
        if (fixAspectRatioAndTopCropImageView != null) {
            i17 = R.id.c_5;
            TextView textView = (TextView) q5.b.a(viewInflate, R.id.c_5);
            if (textView != null) {
                i17 = R.id.c_r;
                TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.c_r);
                if (textView2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                    i17 = R.id.hoo;
                    Button button = (Button) q5.b.a(viewInflate, R.id.hoo);
                    if (button != null) {
                        i17 = R.id.f42539kk0;
                        TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.f42539kk0);
                        if (textView3 != null) {
                            i17 = R.id.ouk;
                            MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) q5.b.a(viewInflate, R.id.ouk);
                            if (mMRoundCornerImageView != null) {
                                this.f130596f = new gu2.g(constraintLayout, fixAspectRatioAndTopCropImageView, textView, textView2, constraintLayout, button, textView3, mMRoundCornerImageView);
                                return;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    public JoinRoomExternalConfirmView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
