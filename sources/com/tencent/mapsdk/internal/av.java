package com.tencent.mapsdk.internal;

import android.content.Context;
import com.tencent.tencentmap.mapsdk.maps.interfaces.Collision;
import com.tencent.tencentmap.mapsdk.maps.model.Animation;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptor;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerCollisionRelationUnit;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;
import java.util.Objects;

/* loaded from: classes11.dex */
public final class av extends au<an> implements Marker {

    /* renamed from: b, reason: collision with root package name */
    public final an f30302b;

    public av(an anVar) {
        this.f30302b = anVar;
    }

    private an b() {
        return this.f30302b;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final MarkerCollisionRelationUnit addCollisionUnit(MarkerOptions markerOptions) {
        return this.f30302b.addCollisionUnit(markerOptions);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || av.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f30302b.getId(), ((av) obj).f30302b.getId());
    }

    @Override // com.tencent.mapsdk.internal.au
    public final /* bridge */ /* synthetic */ ao f_() {
        return this.f30302b;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Alphable
    public final float getAlpha() {
        return this.f30302b.getAlpha();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Anchorable
    public final float getAnchorU() {
        return this.f30302b.getAnchorU();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Anchorable
    public final float getAnchorV() {
        return this.f30302b.getAnchorV();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Accessible
    public final String getContentDescription() {
        an anVar = this.f30302b;
        if (anVar != null) {
            return anVar.getContentDescription();
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Scalable
    public final float getEqualScale() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return 0.0f;
        }
        return anVar.getEqualScale();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final int getHeight(Context context) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return 0;
        }
        return anVar.getHeight(context);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final MarkerOptions getOptions() {
        return this.f30302b.getOptions();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final LatLng getPosition() {
        return this.f30302b.getPosition();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Rotatable
    public final float getRotation() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return 0.0f;
        }
        return anVar.getRotation();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Scalable
    public final float[] getScale() {
        an anVar = this.f30302b;
        return anVar == null ? new float[]{0.0f, 0.0f} : anVar.getScale();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final String getSnippet() {
        return this.f30302b.getSnippet();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Tagable
    public final Object getTag() {
        return this.f30302b.getTag();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final String getTitle() {
        return this.f30302b.getTitle();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final int getWidth(Context context) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return 0;
        }
        return anVar.getWidth(context);
    }

    public final int hashCode() {
        return Objects.hash(this.f30302b.getId());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void hideInfoWindow() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.hideInfoWindow();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Clickable
    public final boolean isClickable() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return false;
        }
        return anVar.isClickable();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Collisionable
    public final boolean isCollisionBy(Collision collision) {
        an anVar = this.f30302b;
        if (anVar != null) {
            return anVar.isCollisionBy(collision);
        }
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Draggable
    public final boolean isDraggable() {
        return this.f30302b.isDraggable();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final boolean isFastLoad() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return false;
        }
        return anVar.isFastLoad();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final boolean isInfoWindowEnable() {
        return this.f30302b.isInfoWindowEnable();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final boolean isInfoWindowShown() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return false;
        }
        return anVar.isInfoWindowShown();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void refreshInfoWindow() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.refreshInfoWindow();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void removeCollisionUnit(MarkerCollisionRelationUnit markerCollisionRelationUnit) {
        this.f30302b.removeCollisionUnit(markerCollisionRelationUnit);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Alphable
    public final void setAlpha(float f16) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setAlpha(f16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Anchorable
    public final void setAnchor(float f16, float f17) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setAnchor(f16, f17);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Animationable
    public final void setAnimation(Animation animation) {
        an anVar = this.f30302b;
        if (anVar == null || animation == null) {
            return;
        }
        anVar.setAnimation(animation);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Clickable
    public final void setClickable(boolean z16) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setClickable(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Collisionable
    public final void setCollisions(Collision... collisionArr) {
        an anVar = this.f30302b;
        if (anVar != null) {
            anVar.setCollisions(collisionArr);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Accessible
    public final void setContentDescription(String str) {
        an anVar = this.f30302b;
        if (anVar != null) {
            anVar.setContentDescription(str);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Draggable
    public final void setDraggable(boolean z16) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setDraggable(z16);
        an anVar2 = this.f30302b;
        anVar2.setFixingPointEnable(!z16 && anVar2.b());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Scalable
    public final void setEqualScale(float f16) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setEqualScale(f16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setFastLoad(boolean z16) {
        this.f30302b.setFastLoad(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setFixingPoint(int i16, int i17) {
        this.f30302b.setFixingPoint(i16, i17);
        this.f30302b.setDraggable(false);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setFixingPointEnable(boolean z16) {
        this.f30302b.setFixingPointEnable(z16);
        if (this.f30302b.isDraggable()) {
            setDraggable(!z16);
        }
        if (z16) {
            return;
        }
        an anVar = this.f30302b;
        anVar.setPosition(anVar.getPosition());
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setIcon(BitmapDescriptor bitmapDescriptor) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setIcon(bitmapDescriptor);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setIconLooper(BitmapDescriptor bitmapDescriptor, boolean z16, int i16) {
        this.f30302b.setIconLooper(bitmapDescriptor, z16, i16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setInfoWindowAnchor(float f16, float f17) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setInfoWindowAnchor(f16, f17);
        refreshInfoWindow();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setInfoWindowEnable(boolean z16) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setInfoWindowEnable(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setInfoWindowOffset(int i16, int i17) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setInfoWindowOffset(i16, i17);
        refreshInfoWindow();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setOnTop() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setOnTop();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setPosition(LatLng latLng) {
        an anVar = this.f30302b;
        if (anVar == null || latLng == null) {
            return;
        }
        anVar.setPosition(latLng);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Rotatable
    public final void setRotation(float f16) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setRotation(f16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Scalable
    public final void setScale(float f16, float f17) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setScale(f16, f17);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setSnippet(String str) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setSnippet(str);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Tagable
    public final void setTag(Object obj) {
        this.f30302b.setTag(obj);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void setTitle(String str) {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.setTitle(str);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.Marker
    public final void showInfoWindow() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return;
        }
        anVar.showInfoWindow();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Animationable
    public final boolean startAnimation() {
        an anVar = this.f30302b;
        if (anVar == null) {
            return false;
        }
        return anVar.startAnimation();
    }

    public final String toString() {
        return "MarkerOverlay{id='" + getId() + "'nativeId='" + this.f30302b.a() + "'}";
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Animationable
    public final void startAnimation(Animation animation) {
        setAnimation(animation);
        startAnimation();
    }
}
