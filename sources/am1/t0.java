package am1;

import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.j2;
import com.tencent.mm.plugin.car_license_plate.ui.CarLicensePlateListUI;
import java.util.List;

/* loaded from: classes3.dex */
public final class t0 extends androidx.recyclerview.widget.z {
    public t0(CarLicensePlateListUI carLicensePlateListUI) {
    }

    @Override // androidx.recyclerview.widget.l3, androidx.recyclerview.widget.k2
    public boolean b(h3 oldHolder, h3 newHolder, j2 preInfo, j2 postInfo) {
        kotlin.jvm.internal.o.g(oldHolder, "oldHolder");
        kotlin.jvm.internal.o.g(newHolder, "newHolder");
        kotlin.jvm.internal.o.g(preInfo, "preInfo");
        kotlin.jvm.internal.o.g(postInfo, "postInfo");
        j(oldHolder);
        h(oldHolder);
        j(newHolder);
        h(newHolder);
        return false;
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.k2
    public boolean g(h3 viewHolder, List payloads) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        return (viewHolder instanceof u0) || super.g(viewHolder, payloads);
    }

    @Override // androidx.recyclerview.widget.z, androidx.recyclerview.widget.l3
    public boolean t(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder instanceof u0) {
            super.t(holder);
            return true;
        }
        j(holder);
        h(holder);
        return false;
    }
}
