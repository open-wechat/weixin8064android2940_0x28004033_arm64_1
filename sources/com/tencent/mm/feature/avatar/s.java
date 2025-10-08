package com.tencent.mm.feature.avatar;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.ipcinvoker.wx_extension.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.MaskImageButton;

@cv4.b(dependencies = {p0.class})
/* loaded from: classes4.dex */
public final class s extends bv4.w implements rt.y {
    public void aa(ImageView imageView, String str) {
        if (imageView == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        imageView.toString();
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof f) {
            m2.j("MicroMsg.AnyProcessAvatarAttacher", "attachAvatar, AvatarBitmapDrawable already set", null);
            ((f) drawable).a(str);
            return;
        }
        f fVar = new f(str);
        if (!(imageView instanceof MaskImageButton) && (imageView.isClickable() || imageView.isLongClickable())) {
            try {
                imageView.setOnTouchListener(new b(fVar, imageView));
            } catch (Exception e16) {
                m2.n(fVar.f62046a, e16, "attachToView fail", new Object[0]);
            }
        }
        imageView.setImageDrawable(fVar);
    }
}
