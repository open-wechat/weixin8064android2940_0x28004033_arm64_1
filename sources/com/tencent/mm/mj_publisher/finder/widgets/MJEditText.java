package com.tencent.mm.mj_publisher.finder.widgets;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oa.b;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/widgets/MJEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "", b.INDEX, "Loh5/f0;", "setSelection", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class MJEditText extends AppCompatEditText {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MJEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public final int b(int i16) {
        if (i16 < 0) {
            i16 = 0;
        }
        Editable text = getText();
        int length = text != null ? text.length() : 0;
        return i16 > length ? length : i16;
    }

    @Override // android.widget.EditText
    public void setSelection(int i16, int i17) {
        super.setSelection(b(i16), b(i17));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MJEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }

    @Override // android.widget.EditText
    public void setSelection(int i16) {
        super.setSelection(b(i16));
    }
}
